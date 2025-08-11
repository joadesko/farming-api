package app.adi.compas.mapper;

import app.adi.compas.dto.GrantResponseDTO;
import app.adi.compas.dto.GrantResponseMobileDTO;
import app.adi.compas.entity.GrantResponseEntity;

public class GrantResponseMapper {
	public static GrantResponseDTO toGrantResponseDTO(GrantResponseEntity entity) {
		return GrantResponseDTO.builder()
				.id(entity.getId())
				.processedBy(entity.getProcessedBy())
				.date(entity.getApprovalDate())
				.approval(entity.getApprovalData())
				.reason(entity.getReason())
				.grantRequestId(entity.getGrantRequestId())
				.build();
	}
	
	public static GrantResponseMobileDTO toGrantResponseMobileDTO(GrantResponseEntity entity) {
		return GrantResponseMobileDTO.builder()
				.id(entity.getId())
				.processedBy(entity.getProcessedBy())
				.date(entity.getApprovalDate())
				.approval(entity.getApprovalData())
				.reason(entity.getReason())
				.grantRequestId(entity.getGrantRequestId())
				.hash(entity.getHash())
				.build();
	}
	
	public static GrantResponseEntity toGrantResponseEntity(GrantResponseDTO dto) {
		return GrantResponseEntity.builder()
				.id(dto.getId())
				.processedBy(dto.getProcessedBy())
				.approvalDate(dto.getDate())
				.approvalData(dto.getApproval())
				.reason(dto.getReason())
				.grantRequestId(dto.getGrantRequestId())
				.build();
	}
}
