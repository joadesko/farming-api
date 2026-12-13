package app.adi.compas.rest;

import app.adi.compas.dto.PaymentMethodDTO;
import app.adi.compas.service.PaymentMethodService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "PaymentMethod API")
@Hidden
public class PaymentMethodController {
	private final PaymentMethodService paymentMethodService;
	
	@GetMapping("/payment-methods")
	public ResponseEntity<List<PaymentMethodDTO>> retrievePaymentMethods() {
		log.info("Retrieving all payment methods");
		return ResponseEntity.status(HttpStatus.OK).body(this.paymentMethodService.retrieveAllPaymentMethods());
	}

	
}
