package app.adi.authorization.service;

import app.adi.authorization.constant.CampaignSortedColumn;
import app.adi.authorization.dto.*;
import app.adi.authorization.entity.CampaignEntity;
import app.adi.authorization.exception.NotFoundException;
import app.adi.authorization.mapper.CampaignMapper;
import app.adi.authorization.pagination.Order;
import app.adi.authorization.pagination.PagedResults;
import app.adi.authorization.repository.CampaignRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
public class CampaignService {
	private final CampaignRepository campaignRepository;
	
	public CampaignDTO createCampaign(CampaignDTO campaignDTO) {
		CampaignEntity entity = CampaignMapper.toCampaignEntity(campaignDTO);
		entity.setCreated(LocalDateTime.now());
		this.campaignRepository.save(entity);
		log.info("Campaign created campaign id, name : [{}, {}]", entity.getCampaignId(), entity.getName());
		return CampaignMapper.toCampaignDTO(entity);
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
		List<CampaignEntity> campaignEntities = this.campaignRepository.findCampaignEntitiesByEndedOnIsNull();
		return campaignEntities.stream().map(CampaignMapper::toBaseCampaignDTO).toList();
	}
	public List<BaseCampaignDTO> getAllCampaigns() {
		log.info("Retrieve all campaigns for mobile needs");
		List<CampaignEntity> campaignEntities = this.campaignRepository.findAll();
		return campaignEntities.stream().map(CampaignMapper::toBaseCampaignDTO).toList();
	}
	
	public CampaignDTO updateCampaign(Integer campaignId, CampaignDTO campaignDTO)  {
		CampaignEntity campaign = this.campaignRepository.findById(campaignId)
				.orElseThrow(()->new NotFoundException("Campaign not found"));
		campaignDTO.setCampaignId(campaign.getCampaignId());
		CampaignEntity updatedCampaignEntity = CampaignMapper.toCampaignEntity(campaignDTO);
		updatedCampaignEntity.setCreated(campaign.getCreated());
		updatedCampaignEntity.setLastModified(LocalDateTime.now());
		this.campaignRepository.save(updatedCampaignEntity);
		log.info("Campaign updated");
		return campaignDTO;
	}
	
	public List<CampaignReceiptDTO> retrieveCampaignReceipts() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		AccountDTO accountDTO = ((AuthorizationUserDTO) authentication.getPrincipal()).getAccountDTO();
		return this.campaignRepository.retrieveCampaignsReceipts(accountDTO.getUserId());
		
	}
	
}
