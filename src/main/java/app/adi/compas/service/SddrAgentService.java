package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.SddrAgentCriteriaDTO;
import app.adi.compas.dto.SddrAgentDTO;
import app.adi.compas.dto.SddrAgentPageDTO;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.entity.SddrAgentEntity;
import app.adi.compas.entity.SddrEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.repository.AgentTypeRepository;
import app.adi.compas.repository.SddrAgentRepository;
import app.adi.compas.repository.SddrRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;

import java.util.List;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class SddrAgentService {
	private final SddrRepository sddrRepository;
	private final SddrAgentRepository sddrAgentRepository;
	private final AgentTypeRepository agentTypeRepository;
	private final UserService userService;

	public SddrAgentDTO createSddrAgent(Integer sddrId, SddrAgentDTO dto) {
		SddrEntity sddr = sddrRepository.findById(sddrId)
				.orElseThrow(() -> new NotFoundException("Sddr not found"));
		AgentTypeEntity agentType = agentTypeRepository.findById(dto.getAgentTypeId())
				.orElseThrow(() -> new NotFoundException("Agent type not found"));
		UserEntity user = userService.createUser(dto, ProfileCodeConstant.AGENT,
				List.of(SecurityFunctionConstant.AGENT.name()));
		sddrAgentRepository.save(SddrAgentEntity.builder()
				.userId(user.getUserId())
				.sddrId(sddr.getId())
				.agentTypeId(agentType.getId())
				.build());
		dto.setSddrId(sddr.getId());
		dto.setUserId(user.getUserId());
		log.info("SDDR agent has been created: userId [{}], sddrId [{}]", user.getUserId(), sddr.getId());
		return dto;
	}

	public SddrAgentDTO updateSddrAgent(Integer sddrId, String agentId, SddrAgentDTO dto) {
		SddrEntity sddr = sddrRepository.findById(sddrId)
				.orElseThrow(() -> new NotFoundException("Sddr not found"));
		SddrAgentEntity sddrAgent = sddrAgentRepository.findById(agentId)
				.filter(agent -> sddrId.equals(agent.getSddrId()))
				.orElseThrow(() -> new NotFoundException("Sddr agent not found"));
		AgentTypeEntity agentType = agentTypeRepository.findById(dto.getAgentTypeId())
				.orElseThrow(() -> new NotFoundException("Agent type not found"));
		dto.setUserId(agentId);
		dto.setSddrId(sddr.getId());
		userService.updateUser(dto);
		sddrAgent.setAgentTypeId(agentType.getId());
		sddrAgentRepository.save(sddrAgent);
		log.info("SDDR agent has been updated: userId [{}], sddrId [{}]", agentId, sddr.getId());
		return dto;
	}

	public SddrAgentDTO retrieveSddrAgent(Integer sddrId, String agentId) {
		return sddrAgentRepository.retrieveSddrAgent(sddrId, agentId);
	}

	public PagedResults<SddrAgentPageDTO> retrieveAllSddrAgents(SddrAgentCriteriaDTO criteria,
			UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<SddrAgentPageDTO> agents = sddrAgentRepository.retrieveAllSddrAgents(criteria,
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(agents.getTotalElements(), agents.stream().toList());
	}
}