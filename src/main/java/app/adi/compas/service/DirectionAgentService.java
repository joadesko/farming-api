package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.*;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.entity.DirectionAgentEntity;
import app.adi.compas.entity.DirectionEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class DirectionAgentService {
	private final DirectionRepository directionRepository;
	private final DirectionAgentRepository directionAgentRepository;
	private final AgentTypeRepository agentTypeRepository;
	private final UserService userService;
	
	
	public DirectionAgentDTO createDirectionAgent (Integer directionId, DirectionAgentDTO directionAgentDTO) {
		AgentTypeEntity agentTypeEntity = agentTypeRepository.findById(directionAgentDTO.getAgentTypeId())
				.orElseThrow(() -> new NotFoundException("Agent type not found"));
		DirectionEntity directionEntity = directionRepository.findById(directionId).orElseThrow(() -> new NotFoundException("Direction not found"));
		UserEntity  userEntity = this.userService.createUser(directionAgentDTO, ProfileCodeConstant.AGENT, List.of(SecurityFunctionConstant.AGENT.name()));
		this.directionAgentRepository.save(DirectionAgentEntity.builder().directionId(directionEntity.getId()).userId(userEntity.getUserId())
				.agentTypeId(agentTypeEntity.getId()).build());
		directionAgentDTO.setDirectionId(directionEntity.getId());
		directionAgentDTO.setUserId(userEntity.getUserId());
		log.info("Direction Agent has been created: userId [{}]", directionAgentDTO.getUserId());
		return directionAgentDTO;
		
	}
	
	public DirectionAgentDTO updateDirectionAgent(Integer directionId, String agentId, DirectionAgentDTO directionAgentDTO) {
		DirectionEntity directionEntity = directionRepository.findById(directionId)
				.orElseThrow(() -> new NotFoundException("Direction not found"));
		DirectionAgentEntity directionAgentEntity = directionAgentRepository.findById(agentId)
				.filter(agent -> directionId.equals(agent.getDirectionId()))
				.orElseThrow(() -> new NotFoundException("Direction agent not found"));
		directionAgentDTO.setUserId(agentId);
		directionAgentDTO.setDirectionId(directionEntity.getId());
		AgentTypeEntity agentTypeEntity = agentTypeRepository.findById(directionAgentDTO.getAgentTypeId())
				.orElseThrow(() -> new NotFoundException("Agent type not found"));
		
		this.userService.updateUser(directionAgentDTO);
		directionAgentEntity.setAgentTypeId(agentTypeEntity.getId());
		this.directionAgentRepository.save(directionAgentEntity);
		log.info("Agent has been updated: userId [{}]", agentId);
		return directionAgentDTO;
	}

	public DirectionAgentDTO retrieveDirectionAgent(Integer directionId, String directionAgentId) {
		return this.directionAgentRepository.retrieveDirectionAgent(directionId, directionAgentId);
	}

	public PagedResults<DirectionAgentPageDTO> retrieveAllDirectionAgents(DirectionAgentCriteriaDTO criteria, UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<DirectionAgentPageDTO> agents = this.directionAgentRepository.retrieveAllDirectionAgents(criteria, PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(agents.getTotalElements(), agents.stream().toList());
	}
	
	
}
