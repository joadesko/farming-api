package app.adi.compas.service;

import app.adi.compas.dto.PaymentMethodDTO;
import app.adi.compas.repository.PaymentMethodRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PaymentMethodService {
	private final PaymentMethodRepository paymentMethodRepository;
	
	public List<PaymentMethodDTO> retrieveAllPaymentMethods() {
		log.info("retrieve all payment methods");
		return this.paymentMethodRepository.retrieveAllPaymentMethods();
	}

}

