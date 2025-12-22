package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.dto.UserAgentDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.entity.DirectionAgentEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.repository.DirectionAgentRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class UserAgentService {
	private final AgentTypeService agentTypeService;
	private final DirectionAgentRepository directionAgentRepository;
	private final UserService userService;
	
	public UserAgentDTO createUserAgent(UserAgentDTO userAgentDTO) {
		AgentTypeEntity agentTypeEntity = this.agentTypeService.findAgentTypeById(userAgentDTO.getAgentTypeId());
		UserEntity  userEntity = this.userService.createUser(userAgentDTO, ProfileCodeConstant.AGENT, List.of(SecurityFunctionConstant.AGENT.name()));
		DirectionAgentEntity directionAgentEntity = DirectionAgentEntity.builder().agentTypeId(agentTypeEntity.getId()).userId(userEntity.getUserId()).build();
		this.directionAgentRepository.save(directionAgentEntity);
		log.info("Agent has been created: userId [{}]", userEntity.getUserId());
		return userAgentDTO;
	}
	
//	public UserAgentDTO retrieveAgent(String agentId) {
//		log.info("Retrieving agent : agentId [{}]", agentId);
//		return this.directionAgentRepository.retrieveAgent(agentId);
//	}
	
	public UserAgentDTO updateUserAgent(String agentId, UserAgentDTO userAgentDTO) {
		userAgentDTO.setUserId(agentId);
		AgentTypeEntity agentTypeEntity = this.agentTypeService.findAgentTypeById(userAgentDTO.getAgentTypeId());
		UserDTO agent = this.userService.updateUser(userAgentDTO);
		DirectionAgentEntity directionAgentEntity = DirectionAgentEntity.builder().agentTypeId(agentTypeEntity.getId()).userId(agent.getUserId()).build();
		this.directionAgentRepository.save(directionAgentEntity);
		log.info("Agent has been updated: userId [{}]", userAgentDTO.getUserId());
		return userAgentDTO;
	}
	
//	public PagedResults<UserAgentPageDTO> retrieveAllAgents(AgentCriteriaDTO agentCriteriaDTO, UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
//		Page<UserAgentPageDTO> agents = this.directionAgentRepository.retrieveAllAgents(agentCriteriaDTO, PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
//		return new PagedResults<>(agents.getTotalElements(), agents.stream().toList());
//	}
	
	
}
