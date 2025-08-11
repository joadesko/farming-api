package app.adi.compas.mapper;

import app.adi.compas.dto.ProfileDTO;
import app.adi.compas.entity.ProfileEntity;

public class ProfileMapper {
	public static ProfileEntity toProfile(ProfileDTO profileDTO) {
		return ProfileEntity.builder()
				.profileCode(profileDTO.getProfileCode())
				.profileName(profileDTO.getProfileName())
				.build();
	}
	
	public static ProfileDTO toProfileDTO(ProfileEntity profileEntity) {
		return ProfileDTO.builder()
				.profileId(profileEntity.getProfileId())
				.profileCode(profileEntity.getProfileCode())
				.profileName(profileEntity.getProfileName())
				.build();
	}
}
