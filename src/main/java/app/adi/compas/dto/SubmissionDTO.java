package app.adi.compas.dto;

import app.adi.compas.entity.GrantRequestEntity;
import app.adi.compas.entity.GrantResponseEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.mapper.GrantRequestMapper;
import app.adi.compas.mapper.GrantResponseMapper;
import app.adi.compas.mapper.UserMapper;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
public class SubmissionDTO {
	private final GrantRequestDTO grantRequest;
	private final UserDTO producer;
	private final GrantResponseDTO grantResponse;
	@Setter
	private List<UserDTO> suppliers;
	@Setter
	private List<CropDTO> crops;
	@Setter
	private List<FertilizerDTO> fertilizers;
	
	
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
