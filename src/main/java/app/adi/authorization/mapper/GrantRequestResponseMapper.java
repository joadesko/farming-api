package app.adi.authorization.mapper;

import app.adi.authorization.dto.GrantRequestResponseDTO;
import app.adi.authorization.entity.GrantRequestResponseEntity;

public class GrantRequestResponseMapper {
	public static GrantRequestResponseDTO toGrantRequestResponseDTO(GrantRequestResponseEntity entity) {
		return GrantRequestResponseDTO.builder()
				.id(entity.getId())
				.approvedBy(entity.getApprovedBy())
				.approvalDate(entity.getApprovalDate())
				.approvalData(entity.getApprovalData())
				.grantRequest(GrantRequestMapper.toGrantRequestDTO(entity.getGrantRequest()))

				.build();
	}
	public static GrantRequestResponseEntity toGrantRequestResponseEntity(GrantRequestResponseDTO dto) {
		return GrantRequestResponseEntity.builder()
				.id(dto.getId())
				.approvedBy(dto.getApprovedBy())
				.approvalDate(dto.getApprovalDate())
				.approvalData(dto.getApprovalData())
				.grantRequest(GrantRequestMapper.toGrantRequestEntity(dto.getGrantRequest()))
				.build();
	}
}
