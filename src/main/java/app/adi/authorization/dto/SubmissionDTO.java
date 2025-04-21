package app.adi.authorization.dto;

import app.adi.authorization.entity.GrantRequestEntity;
import app.adi.authorization.entity.GrantResponseEntity;
import app.adi.authorization.entity.UserEntity;
import app.adi.authorization.mapper.GrantRequestMapper;
import app.adi.authorization.mapper.GrantResponseMapper;
import app.adi.authorization.mapper.UserMapper;
import lombok.Getter;

@Getter
public class SubmissionDTO {
	private final GrantRequestDTO grantRequest;
	private final UserDTO producer;
	private final GrantResponseDTO grantResponse;
	
	public SubmissionDTO(GrantRequestEntity grantRequestEntity, UserEntity userEntity, GrantResponseEntity grantResponseEntity) {
		this.producer = UserMapper.toUserDTO(userEntity);
		if (grantResponseEntity != null) {
			this.grantResponse = GrantResponseMapper.toGrantResponseDTO(grantResponseEntity);
			this.grantResponse.setCampaignId(grantRequestEntity.getCampaignId());
			
		}
		else {
			this.grantResponse = new GrantResponseDTO();
		}
		this.grantRequest = GrantRequestMapper.toGrantRequestDTO(grantRequestEntity);
		
	}
	
}
