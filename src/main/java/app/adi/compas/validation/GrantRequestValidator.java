package app.adi.compas.validation;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.GrantResponseDTO;
import app.adi.compas.dto.mobile.MobileFertilizerDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.entity.GrantRequestEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.repository.CampaignGovernmentAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import app.adi.compas.repository.CropRepository;
import app.adi.compas.repository.FertilizerRepository;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.GrantResponseRepository;
import lombok.AllArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

@Component
@AllArgsConstructor
public class GrantRequestValidator {
	private final GrantResponseRepository grantResponseRepository;
	private final FertilizerRepository fertilizerRepository;
	private final GrantRequestRepository grantRequestRepository;
	
	private final CampaignRepository campaignRepository;
	private final CampaignGovernmentAllocationRepository allocationRepository;
	private final CropRepository cropRepository;

	public void validateGrantRequest(MobileGrantRequestDTO dto) {
		if (dto.getCampaignId() == null || campaignRepository.findOpenCampaigns(dto.getDate()).stream()
				.noneMatch(c -> c.getCampaignId().equals(dto.getCampaignId()))) {
			throw new FunctionalValidationException("CAMPAIGN_CLOSED", "Campagne indisponible");
		}
		if (grantRequestRepository.hasActiveRequest(dto.getCampaignId(), dto.getUserId())) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_SUBMITTED.getCode(),
					ValidationError.REQUEST_ALREADY_SUBMITTED.getDefaultMessage());
		}
		if (CollectionUtils.isEmpty(dto.getClaimedFields()) || CollectionUtils.isEmpty(dto.getClaimedFertilizers())) {
			throw new FunctionalValidationException("INCOMPLETE_REQUEST", "Cultures et engrais obligatoires");
		}
		float total = 0;
		for (var field : dto.getClaimedFields()) {
			if (field == null || field.getCropType() == null || !cropRepository.existsById(field.getCropType())
					|| !Float.isFinite(field.getArea()) || field.getArea() <= 0) {
				throw new FunctionalValidationException("INVALID_CROP", "Culture ou surface invalide");
			}
			total += field.getArea();
		}
		if (!Float.isFinite(total)) {
			throw new FunctionalValidationException("INVALID_AREA", "Surface invalide");
		}
		dto.setFieldArea(total);
		List<Integer> allowed = allocationRepository.fertilizerTypeIds(dto.getCampaignId());
		for (var item : dto.getClaimedFertilizers()) {
			if (item == null || item.getFertilizerType() == null || !allowed.contains(item.getFertilizerType())
					|| !Float.isFinite(item.getRequestedQuantity()) || item.getRequestedQuantity() <= 0) {
				throw new FunctionalValidationException("INVALID_FERTILIZER", "Engrais ou quantité invalide");
			}
			item.setSuggestedQuantity(0);
		}
	}

	public void validateGrantRequestResponse(GrantResponseDTO dto, GrantRequestEntity request) {
		if (request.getValidated() != null || grantResponseRepository.findByGrantRequestId(request.getId()).isPresent()) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_STUDY.getCode(),
					ValidationError.REQUEST_ALREADY_STUDY.getDefaultMessage());
		}
		var approval = dto.getApproval();
		boolean hasReason = dto.getReason() != null && !dto.getReason().isBlank();
		if (approval == null) {
			if (!hasReason) {
				throw new FunctionalValidationException("MISSING_REASON", "Motif du refus obligatoire");
			}
			return;
		}
		if (hasReason || CollectionUtils.isEmpty(approval.getFertilizers())
				|| !Float.isFinite(approval.getAcceptedArea()) || approval.getAcceptedArea() < 0
				|| approval.getAcceptedArea() > request.getRequestData().getFieldArea()
				|| !Float.isFinite(approval.getPaymentAmount()) || approval.getPaymentAmount() < 0) {
			throw new FunctionalValidationException("INVALID_APPROVAL", "Approbation invalide");
		}

		var remaining = new HashMap<Integer, Float>();
		for (var claim : request.getRequestData().getClaimedFertilizers()) {
			remaining.merge(claim.getFertilizerType(), claim.getRequestedQuantity(), Float::sum);
		}
		var allowed = allocationRepository.fertilizerTypeIds(request.getCampaignId());
		var ids = new HashSet<Integer>();
		for (var item : approval.getFertilizers()) {
			if (item == null || item.getFertilizer() == null || item.getFertilizer().getId() == null
					|| !ids.add(item.getFertilizer().getId()) || !Float.isFinite(item.getGrantedQuantity())
					|| item.getGrantedQuantity() <= 0 || !Float.isFinite(item.getGrantedPercent())
					|| item.getGrantedPercent() < 0 || item.getGrantedPercent() > 100) {
				throw new FunctionalValidationException("INVALID_FERTILIZER", "Engrais ou quantité invalide");
			}
			var fertilizer = fertilizerRepository.findById(item.getFertilizer().getId()).orElseThrow(() ->
					new FunctionalValidationException("INVALID_FERTILIZER", "Engrais inconnu"));
			Integer type = fertilizer.getFertilizerType().getId();
			float available = remaining.getOrDefault(type, 0f);
			if (!allowed.contains(type) || item.getGrantedQuantity() > available) {
				throw new FunctionalValidationException("INVALID_QUANTITY", "Engrais non demandé ou quantité excessive");
			}
			remaining.put(type, available - item.getGrantedQuantity());
			item.setFertilizer(new MobileFertilizerDTO(fertilizer.getId(), fertilizer.getName(), fertilizer.getUnit()));
		}
	}
}
