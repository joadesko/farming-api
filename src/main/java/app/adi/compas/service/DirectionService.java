package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.DirectionDTO;
import app.adi.compas.dto.DirectionUserCriteriaDTO;
import app.adi.compas.dto.DirectionUserDTO;
import app.adi.compas.entity.DirectionEntity;
import app.adi.compas.entity.DirectionUserEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.entity.UserProfileEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.DirectionMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.DirectionRepository;
import app.adi.compas.repository.DirectionUserRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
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
public class DirectionService {
	private final DirectionRepository directionRepository;
	private final UserService userService;
	private final UserRepository userRepository;
	private final DirectionUserRepository directionUserRepository;
	private final UserProfileRepository userProfileRepository;
	
	public DirectionDTO updateDirection(Integer directionId, DirectionDTO dto) {
		DirectionEntity directionEntity = this.directionRepository.findById(directionId).orElseThrow(() ->  new NotFoundException("Direction not found"));
		dto.setId(directionId);
		directionEntity.setAcronym(dto.getAcronym());
		directionEntity.setName(dto.getName());
		directionEntity.setContact(dto.getContact());
		directionEntity.setAddress(dto.getAddress());
		this.directionRepository.save(directionEntity);
		log.info("Direction has been updated: id [{}]", directionEntity.getId());
		return dto;
	}
	
	public DirectionDTO retrieveDirection(String userId) {
		DirectionEntity directionEntity = this.directionRepository.retrieveDirection(userId).orElseThrow(() ->  new NotFoundException("Direction not found"));
		return DirectionMapper.toDirectionDTO(directionEntity);
	}
	
	public DirectionUserDTO createDirectionUser (Integer directionId, DirectionUserDTO directionUserDTO) {
		this.directionRepository.findById(directionId)
				.orElseThrow(() -> new NotFoundException("Direction not found"));
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(directionUserDTO.getProfileCode());
		List<String> roles = directionUserDTO.getRoles().stream().map(Enum::name).toList();
		UserEntity user = this.userService.createUser(directionUserDTO, profileCodeConstant, roles);
		this.directionUserRepository.save(DirectionUserEntity.builder().userId(user.getUserId()).directionId(directionId).build());
		directionUserDTO.setUserId(user.getUserId());
		log.info("User has been created: userId [{}]", user.getUserId());
		return directionUserDTO;
	}
	
	public DirectionUserDTO updateDirectionUser(Integer directionId, String userId, DirectionUserDTO directionUserDTO) {
		if (!this.directionUserRepository.existsByUserIdAndDirectionId(userId, directionId)) {
			throw new NotFoundException("Direction user not found");
		}
		directionUserDTO.setUserId(userId);
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(directionUserDTO.getProfileCode());
		List<String> roles = directionUserDTO.getRoles().stream().map(Enum::name).toList();
		this.userService.updateUserAndRoles(directionUserDTO, profileCodeConstant, roles);
		log.info("DirectionUser has been updated: userId [{}]", userId);
		return directionUserDTO;
	}
	
	public DirectionUserDTO retrieveDirectionUser(Integer directionId, String userId) {
		DirectionUserDTO directionUserDTO = this.directionUserRepository.retrieveDirectionUser(directionId, userId);
		if (directionUserDTO == null) {
			throw new NotFoundException("Direction user not found");
		}
		UserProfileEntity userProfileEntity =  userProfileRepository.findByUserId(userId).orElseThrow(() -> new NotFoundException("User profile not found"));
		directionUserDTO.setRoles(userProfileEntity.getSecurityFunctions().stream().map(securityFunctionEntity -> SecurityFunctionConstant.getSecurityFunctionConstant(securityFunctionEntity.getRole())).toList());
		log.info("DirectionUser with id [{}] from direction [{}] been retrieved", userId, directionId);
		return directionUserDTO;
	}
	
	
	public PagedResults<DirectionUserDTO> retrieveAllDirectionUsers(DirectionUserCriteriaDTO directionUserCriteriaDTO, UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		if (directionUserCriteriaDTO == null || directionUserCriteriaDTO.getDirectionId() == null) {
			throw new NotFoundException("Direction not found");
		}
		Page<DirectionUserDTO> internalUsers = this.directionUserRepository.retrieveAllDirectionUsers(directionUserCriteriaDTO, PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(internalUsers.getTotalElements(), internalUsers.stream().toList());
	}
	
	
}
