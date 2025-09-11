package app.adi.compas.repository;

import app.adi.compas.dto.PaymentMethodDTO;
import app.adi.compas.entity.PaymentMethodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface PaymentMethodRepository extends JpaRepository<PaymentMethodEntity, Integer> {
	@Query(
    value = """
     SELECT new app.adi.compas.dto.PaymentMethodDTO(p.id, p.name) FROM PaymentMethodEntity p
    """
	)
	List<PaymentMethodDTO> retrieveAllPaymentMethods();
}
