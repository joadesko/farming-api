package app.adi.compas.mapper;

import app.adi.compas.dto.CompanyPaymentMethodDTO;
import app.adi.compas.entity.CompanyPaymentMethodEntity;

public class CompanyPaymentMethodMapper {
	
	public static CompanyPaymentMethodEntity toEntity(CompanyPaymentMethodDTO dto) {
		return CompanyPaymentMethodEntity.builder()
				.id(dto.getId())
				.companyId(dto.getCompanyId())
				.paymentMethodId(dto.getPaymentMethodId())
				.phoneNumbers(dto.getPhoneNumbers())
				.build();
	}
}
