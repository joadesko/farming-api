package app.adi.authorization.mapper;

import app.adi.authorization.dto.PaymentMethodDTO;
import app.adi.authorization.entity.PaymentMethodEntity;

public class PaymentMethodMapper {
	public static PaymentMethodDTO toPaymentMethodDTO( PaymentMethodEntity entity) {
		return PaymentMethodDTO.builder()
				.paymentMethodId(entity.getPaymentMethodId())
				.paymentMethodName(entity.getPaymentMethodName())
				.paymentMethodReference(entity.getPaymentMethodReference())
				.build();
	}
	
}
