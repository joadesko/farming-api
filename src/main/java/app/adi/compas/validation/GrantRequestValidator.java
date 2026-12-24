package app.adi.compas.validation;

import app.adi.compas.constant.ValidationError;
import app.adi.compas.dto.GrantResponseDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.entity.GrantResponseEntity;
import app.adi.compas.exception.FunctionalValidationException;
import app.adi.compas.repository.CampaignGovernmentAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import app.adi.compas.repository.CropRepository;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.GrantResponseRepository;
import lombok.AllArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class GrantRequestValidator {
	private final GrantResponseRepository grantResponseRepository;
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

	public void validateGrantRequestResponse(GrantResponseDTO dto) {
		Optional<GrantResponseEntity> grantResponseEntity = this.grantResponseRepository.findByGrantRequestId(dto.getGrantRequestId());
		if (grantResponseEntity.isPresent()) {
			throw new FunctionalValidationException(ValidationError.REQUEST_ALREADY_STUDY.getCode(), ValidationError.REQUEST_ALREADY_STUDY.getDefaultMessage());
		}
	}
}
