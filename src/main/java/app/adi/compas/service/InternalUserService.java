package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.InternalUserCriteriaDTO;
import app.adi.compas.dto.InternalUserDTO;
import app.adi.compas.entity.InternalUserEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.entity.UserProfileEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.UserMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.InternalUserRepository;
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

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class InternalUserService {
	private final UserService userService;
	private final UserRepository userRepository;
	private final InternalUserRepository internalUserRepository;
	private final UserProfileRepository userProfileRepository;

	
	
	public InternalUserDTO createInternalUser(InternalUserDTO internalUserDTO) {
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(internalUserDTO.getProfileCode());
		List<String> roles = internalUserDTO.getRoles().stream().map(Enum::name).toList();
		UserEntity user = this.userService.createUser(internalUserDTO, profileCodeConstant, roles);
		this.internalUserRepository.save(InternalUserEntity.builder().internalUserId(user.getUserId()).build());
		internalUserDTO.setUserId(user.getUserId());
		log.info("User has been created: userId [{}]", user.getUserId());
		return internalUserDTO;
	}
	
	public InternalUserDTO updateInternalUser(String userId, InternalUserDTO internalUserDTO) {
		internalUserDTO.setUserId(userId);
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(internalUserDTO.getProfileCode());
		List<String> roles = internalUserDTO.getRoles().stream().map(Enum::name).toList();
		this.userService.updateUserAndRoles(internalUserDTO, profileCodeConstant, roles);
		log.info("User has been updated: userId [{}]", userId);
		return internalUserDTO;
	}
	
	public InternalUserDTO retrieveInternalUser(String internalUserId) {
		UserEntity  user = this.userRepository.findById(internalUserId).orElseThrow(() -> new NotFoundException("User not found"));
		UserProfileEntity userProfileEntity =this.userProfileRepository.findByUserId(user.getUserId()).orElseThrow(() -> new NotFoundException("User profile not found"));
		InternalUserDTO internalUserDTO = UserMapper.toInternalUserDTO(user);
		internalUserDTO.setProfileCode(userProfileEntity.getProfile().getProfileCode());
		internalUserDTO.setRoles(userProfileEntity.getSecurityFunctions().stream().map(securityFunctionEntity -> SecurityFunctionConstant.getSecurityFunctionConstant(securityFunctionEntity.getRole())).toList());
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(internalUserDTO.getProfileCode());
		List<String> roles = internalUserDTO.getRoles().stream().map(Enum::name).toList();
		this.userService.updateUserAndRoles(internalUserDTO, profileCodeConstant, roles);
		log.info("InternalUser with id [{}] been retrieved", internalUserId);
		return internalUserDTO;
	}
	
	
	public PagedResults<InternalUserDTO> retrieveAllInternalUsers(InternalUserCriteriaDTO internalUserCriteriaDTO, UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<InternalUserDTO> internalUsers = this.internalUserRepository.retrieveAllInternalUsers(internalUserCriteriaDTO, PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(internalUsers.getTotalElements(), internalUsers.stream().toList());
	}
	
	
	
}
