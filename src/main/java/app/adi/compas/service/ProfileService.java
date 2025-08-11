package app.adi.compas.service;

import app.adi.compas.dto.ProfileDTO;
import app.adi.compas.entity.ProfileEntity;
import app.adi.compas.mapper.ProfileMapper;
import app.adi.compas.repository.ProfileRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class ProfileService {
	private final ProfileRepository profileRepository;
	
	public ProfileDTO createProfile(ProfileDTO profileDTO) {
		ProfileEntity profileEntity = this.profileRepository.save(ProfileMapper.toProfile(profileDTO));
		log.info("Created profile: profileName [{}]", profileEntity.getProfileName());
		return ProfileMapper.toProfileDTO(profileEntity);
	}
	
	public List<ProfileDTO> getAllProfiles() {
		log.info("Get all profiles");
		return this.profileRepository.findAll().stream().map(ProfileMapper::toProfileDTO).toList();
	}

}

