package app.adi.compas.service;

import app.adi.compas.constant.CampaignSortedColumn;
import app.adi.compas.dto.*;
import app.adi.compas.dto.mobile.MobileCampaignDTO;
import app.adi.compas.dto.mobile.MobileFertilizerDTO;
import app.adi.compas.dto.mobile.MobileGrantRequestDTO;
import app.adi.compas.entity.CampaignEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.CampaignMapper;
import app.adi.compas.mapper.GrantRequestMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.CampaignGovernmentAllocationRepository;
import app.adi.compas.repository.CampaignRepository;
import app.adi.compas.repository.GrantRequestRepository;
import app.adi.compas.repository.GrantResponseRepository;
import app.adi.compas.validation.CampaignValidator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignService {
	private final CampaignRepository campaignRepository;
	private final CampaignValidator campaignValidator;
	private final GrantRequestRepository grantRequestRepository;
	private final GrantResponseRepository grantResponseRepository;
	private final CampaignGovernmentAllocationRepository campaignGovernmentAllocationRepository;
	private final CampaignGovernmentAllocationService campaignGovernmentAllocationService;
	private final CampaignCompanyAllocationService campaignCompanyAllocationService;
	
	@Transactional
	public CampaignDTO createCampaign(CampaignDTO campaignDTO) {
		campaignDTO.setCampaignId(null);
		campaignDTO.setCreatedBy(getAccountDTO().getUserId());
		campaignDTO.setUpdatedBy(null);
		campaignValidator.validateCampaign(campaignDTO);
		CampaignEntity entity = CampaignMapper.toCampaignEntity(campaignDTO);
		entity.setCreatedOn(LocalDateTime.now(ZoneOffset.UTC));
		this.campaignRepository.save(entity);
		campaignDTO.setCampaignId(entity.getCampaignId());
		log.info("Campaign created campaign id, name : [{}, {}]", entity.getCampaignId(), entity.getName());
		return campaignDTO;
	}
	
	public PagedResults<CampaignDTO> getCampaigns(CampaignSortedColumn sortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		log.info("Retrieve all campaigns");
		Page<CampaignEntity> campaigns = this.campaignRepository.findAll(PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, sortedColumn.getColumn()));
		return new PagedResults<>(campaigns.getTotalElements(),
				campaigns.stream().map(CampaignMapper::toCampaignDTO).toList());
	}
	
	public CampaignDTO getCampaign(Integer campaignId) {
		log.info("Get campaign with id [{}]", campaignId);
		CampaignEntity campaignEntity = this.campaignRepository.findById(campaignId).orElseThrow(() -> new NotFoundException("Campaign not found"));
		return CampaignMapper.toCampaignDTO(campaignEntity);
	}
	
	public List<BaseCampaignDTO> getOpenedCampaigns() {
		log.info("Retrieve all opened campaigns for mobile needs");
		return campaignRepository.findOpenCampaigns(LocalDateTime.now(ZoneOffset.UTC)).stream()
				.map(CampaignMapper::toBaseCampaignDTO)
				.map(campaign -> {
					campaign.setFertilizerTypeIds(campaignGovernmentAllocationRepository
							.fertilizerTypeIds(campaign.getCampaignId()));
					return campaign;
				}).filter(campaign -> !campaign.getFertilizerTypeIds().isEmpty()).toList();
	}
	
	public List<MobileCampaignDTO> getAllCampaignsAndRelativeData() {
		log.info("Retrieve all campaigns  and relative data for mobile needs");
		List<CampaignEntity> campaignEntities = this.campaignRepository.findAll();
		List<MobileCampaignDTO>  campaignsData = campaignEntities.stream().map(CampaignMapper::toMobileCampaignDTO).toList();
		List<MobileGrantRequestDTO>  requests = this.retrieveAllGrantRequest();
		List<CampaignAllocatedFertilizersDTO> allocatedFertilizers = this.retrieveAllocatedFertilizers();
		
		List<CampaignReceiptDTO> receipts = this.retrieveCampaignReceipts();
		List<MobileGrantResponseDTO> responses = this.retrieveAllGrantResponses();
		
		
		List<MobileCampaignDTO> list = new ArrayList<>();
		for (MobileCampaignDTO campaignsDatum : campaignsData) {
			requests.stream().filter(request -> request.getCampaignId().equals(campaignsDatum.getCampaignId())).findFirst().ifPresent(campaignsDatum::setRequest);
			receipts.stream().filter(receipt -> receipt.getCampaignId().equals(campaignsDatum.getCampaignId())).findFirst().ifPresent(campaignsDatum::setReceipt);
			responses.stream().filter(response -> response.getCampaignId().equals(campaignsDatum.getCampaignId())).findFirst().ifPresent(campaignsDatum::setResponse);
			Optional<CampaignAllocatedFertilizersDTO> campaignAllocatedFertilizersDTO =  allocatedFertilizers.stream().filter(campaignFertilizers -> campaignFertilizers.getCampaignId().equals(campaignsDatum.getCampaignId())).findFirst();
			if (campaignAllocatedFertilizersDTO.isPresent()) {
				List<FertilizerDTO> fertilizers = campaignAllocatedFertilizersDTO.get().getFertilizers();
				List<MobileFertilizerDTO> mobileFertilizers = new ArrayList<>();
				fertilizers.forEach(fertilizer -> mobileFertilizers.add(new MobileFertilizerDTO(fertilizer.getId(), fertilizer.getName(), fertilizer.getUnit())));
				campaignsDatum.setFertilizers(mobileFertilizers);
			}
			list.add(campaignsDatum);
		}
		return list;
	}
	
	@Transactional
	public CampaignDTO updateCampaign(Integer campaignId, CampaignDTO campaignDTO) {
		CampaignEntity campaign = this.campaignRepository.findById(campaignId)
				.orElseThrow(()->new NotFoundException("Campaign not found"));
		campaignDTO.setCampaignId(campaign.getCampaignId());
		campaignDTO.setCreatedBy(campaign.getCreatedBy());
		campaignDTO.setUpdatedBy(getAccountDTO().getUserId());
		campaignValidator.validateCampaign(campaignDTO);
		CampaignEntity updatedCampaignEntity = CampaignMapper.toCampaignEntity(campaignDTO);
		updatedCampaignEntity.setCreatedOn(campaign.getCreatedOn());
		updatedCampaignEntity.setLastModified(LocalDateTime.now(ZoneOffset.UTC));
		this.campaignRepository.save(updatedCampaignEntity);
		log.info("Campaign updated");
		return campaignDTO;
	}
	private AccountDTO getAccountDTO() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return ((AuthorizationUserDTO) authentication.getPrincipal()).getAccountDTO();
	}
	
	private List<MobileGrantRequestDTO> retrieveAllGrantRequest() {
		return this.grantRequestRepository.findByUserId(this.getAccountDTO().getUserId()).stream()
				.map(GrantRequestMapper::toGrantRequestMobileDTO).toList();
	}
	

	public List<CampaignReceiptDTO> retrieveCampaignReceipts() {
		return this.campaignRepository.retrieveCampaignsReceipts(this.getAccountDTO().getUserId());
	}
	
	private List<MobileGrantResponseDTO> retrieveAllGrantResponses() {
		return this.grantResponseRepository.retrieveAllUserGrantResponses(this.getAccountDTO().getUserId());
	}
	
	private List<CampaignAllocatedFertilizersDTO> retrieveAllocatedFertilizers() {
		List<CampaignFertilizerDTO> campaignFertilizerList = this.campaignGovernmentAllocationRepository.retrieveCampaignAllocatedFertilizers();
		return campaignFertilizerList.stream()
				.collect(Collectors.groupingBy(CampaignFertilizerDTO::getCampaignId))
				.entrySet()
				.stream()
				.map(entry -> new CampaignAllocatedFertilizersDTO(entry.getKey(),
						entry.getValue().stream()
								.map(dto -> new FertilizerDTO(
										dto.getId(),
										dto.getName(),
										dto.getUnit(),
										dto.getFertilizerTypeId()
								))
								.toList()
				))
				.toList();
	}
	
	
}



