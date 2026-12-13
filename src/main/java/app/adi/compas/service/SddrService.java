package app.adi.compas.service;

import app.adi.compas.constant.ProfileCodeConstant;
import app.adi.compas.constant.SddrSortedColumn;
import app.adi.compas.constant.SecurityFunctionConstant;
import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.SddrDTO;
import app.adi.compas.dto.SddrUserCriteriaDTO;
import app.adi.compas.dto.SddrUserDTO;
import app.adi.compas.entity.SddrEntity;
import app.adi.compas.entity.SddrUserEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.entity.UserProfileEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.SddrMapper;
import app.adi.compas.mapper.UserMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.SddrRepository;
import app.adi.compas.repository.SddrUserRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static app.adi.compas.constant.SecurityFunctionConstant.*;
import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class SddrService {
	private final SddrRepository sddrRepository;
	private final UserService userService;
	private final UserRepository userRepository;
	private final SddrUserRepository sddrUserRepository;
	private final UserProfileRepository userProfileRepository;
	
	public SddrDTO updateSddr(Integer sddrId, SddrDTO dto) {
		SddrEntity sddrEntity = this.sddrRepository.findById(sddrId).orElseThrow(() ->  new NotFoundException("Sddr not found"));
		dto.setId(sddrId);
		sddrEntity.setName(dto.getName());
		sddrEntity.setContact(dto.getContact());
		sddrEntity.setAddress(dto.getAddress());
		this.sddrRepository.save(sddrEntity);
		log.info("Sddr has been updated: id [{}]", sddrEntity.getId());
		return dto;
	}
	public SddrUserDTO createSddrSuperAdminUser (Integer sddrId, SddrUserDTO dto) {
		SddrEntity sddrEntity = this.sddrRepository.findById(sddrId).orElseThrow(() ->  new NotFoundException("Sddr not found"));
		List<String> roles = List.of(CREATE_SDDR_USER.name(), CREATE_AGENT.name(), VALIDATE_FERTILIZER_REQUEST.name(), VIEW_STATISTICS.name());
		UserEntity user = this.userService.createUser(dto, ProfileCodeConstant.SDDR_SUPER_ADMIN, roles);
		this.sddrUserRepository.save(SddrUserEntity.builder().userId(user.getUserId()).sddrId(sddrEntity.getId()).build());
		log.info("Sddr Admin user has been created: userId [{}]", user.getUserId());
		return dto;
	}
	
	public SddrUserDTO updateSddrAdminUser(Integer sddrId, SddrUserDTO dto) {
		SddrUserDTO existingAdmin = this.sddrRepository.retrieveSddrAdminUser(sddrId,
				ProfileCodeConstant.SDDR_SUPER_ADMIN.name());
		if (existingAdmin == null || !Objects.equals(existingAdmin.getUserId(), dto.getUserId())) {
			throw new NotFoundException("Sddr super admin not found");
		}
		this.userService.updateUser(dto);
		log.info("Sddr super admin user has been updated: userId [{}], sddrId [{}]", dto.getUserId(), sddrId);
		return dto;
	}

	public SddrUserDTO retrieveSddrAdmin(Integer sddrId, String userId) {
		return this.sddrRepository.retrieveSddrUser(sddrId, userId, ProfileCodeConstant.SDDR_ADMIN.name());
	}

	public SddrUserDTO updateSddrAdmin(Integer sddrId, String userId, SddrUserDTO dto) {
		SddrUserDTO existingAdmin = this.retrieveSddrAdmin(sddrId, userId);
		if (existingAdmin == null) {
			throw new NotFoundException("Sddr admin not found");
		}
		dto.setUserId(userId);
		dto.setProfileCode(ProfileCodeConstant.SDDR_ADMIN.name());
		this.userService.updateUser(dto);
		log.info("Sddr admin user has been updated: userId [{}], sddrId [{}]", userId, sddrId);
		return dto;
	}
	
	public SddrDTO retrieveSddr(Integer sddrId) {
		SddrEntity  sddr = this.sddrRepository.findById(sddrId).orElseThrow(() -> new NotFoundException("Sddr not found"));
		return SddrMapper.toDto(sddr);
	}

	public SddrDTO retrieveSddrByUserId(String userId) {
		SddrEntity sddr = this.sddrRepository.retrieveSddrByUserId(userId)
				.orElseThrow(() -> new NotFoundException("Sddr not found"));
		return SddrMapper.toDto(sddr);
	}

	public PagedResults<SddrDTO> retrieveAllSddr(SddrSortedColumn sortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<SddrEntity> sddrs = this.sddrRepository.findAll(PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, sortedColumn.getColumn()));
		List<SddrDTO> sddrDTOS = new ArrayList<>();
		sddrs.getContent().forEach(sddrEntity -> sddrDTOS.add(SddrMapper.toDto(sddrEntity)));
		return new PagedResults<>(sddrs.getTotalElements(), sddrDTOS);
	}
	
	public List<SddrDTO> retrieveAllSddrForMobile() {
		List<SddrEntity> sddrs = this.sddrRepository.findAll();
		List<SddrDTO> sddrDTOS = new ArrayList<>();
		sddrs.stream().map(SddrMapper::toDto).forEach(sddrDTOS::add);
		return sddrDTOS;
	}
	
	
	
	public SddrUserDTO createSddrUser (SddrUserDTO dto) {
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(dto.getProfileCode());
		List<String> roles = dto.getRoles().stream().map(Enum::name).toList();
		UserEntity user = this.userService.createUser(dto, profileCodeConstant, roles);
		this.sddrUserRepository.save(SddrUserEntity.builder().userId(user.getUserId()).build());
		log.info("User has been created: userId [{}]", user.getUserId());
		return dto;
	}

	public SddrUserDTO createSddrAdmin(Integer sddrId, SddrUserDTO dto) {
		SddrEntity sddr = sddrRepository.findById(sddrId)
				.orElseThrow(() -> new NotFoundException("Sddr not found"));
		UserEntity user = userService.createUser(dto, ProfileCodeConstant.SDDR_ADMIN,
				List.of(CREATE_AGENT.name()));
		sddrUserRepository.save(SddrUserEntity.builder()
				.userId(user.getUserId())
				.sddrId(sddr.getId())
				.build());
		dto.setUserId(user.getUserId());
		dto.setProfileCode(ProfileCodeConstant.SDDR_ADMIN.name());
		log.info("SDDR admin user has been created: userId [{}], sddrId [{}]", user.getUserId(), sddr.getId());
		return dto;
	}
	
	public SddrUserDTO retrieveSddrAdminUser (Integer sddrId) {
		return this.sddrRepository.retrieveSddrAdminUser(sddrId, ProfileCodeConstant.SDDR_SUPER_ADMIN.name());
	}
	
	public SddrUserDTO updateSddrUser(String userId, SddrUserDTO dto) {
		dto.setUserId(userId);
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(dto.getProfileCode());
		List<String> roles = dto.getRoles().stream().map(Enum::name).toList();
		this.userService.updateUserAndRoles(dto, profileCodeConstant, roles);
		log.info("DirectionUser has been updated: userId [{}]", userId);
		return dto;
	}
	
	public SddrUserDTO retrieveSddrUser(String userId) {
		UserEntity  user = this.userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
		UserProfileEntity userProfileEntity =this.userProfileRepository.findByUserId(user.getUserId()).orElseThrow(() -> new NotFoundException("User profile not found"));
		SddrUserDTO sddrUserDTO = UserMapper.toSddrUserDTO(user);
		sddrUserDTO.setProfileCode(userProfileEntity.getProfile().getProfileCode());
		sddrUserDTO.setRoles(userProfileEntity.getSecurityFunctions().stream().map(securityFunctionEntity -> SecurityFunctionConstant.getSecurityFunctionConstant(securityFunctionEntity.getRole())).toList());
		ProfileCodeConstant profileCodeConstant = ProfileCodeConstant.getProfileCodeConstant(sddrUserDTO.getProfileCode());
		List<String> roles = sddrUserDTO.getRoles().stream().map(Enum::name).toList();
		this.userService.updateUserAndRoles(sddrUserDTO, profileCodeConstant, roles);
		log.info("DirectionUser with id [{}] been retrieved", userId);
		return sddrUserDTO;
	}
	
	
	public PagedResults<SddrUserDTO> retrieveAllSddrUsers(SddrUserCriteriaDTO criteriaDTO, UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<SddrUserDTO> internalUsers = this.sddrUserRepository.retrieveAllSddrUsers(criteriaDTO, PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(internalUsers.getTotalElements(), internalUsers.stream().toList());
	}
	
}
