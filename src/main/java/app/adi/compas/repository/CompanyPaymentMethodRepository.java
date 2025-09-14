package app.adi.compas.repository;

import app.adi.compas.dto.CompanyPaymentMethodDTO;
import app.adi.compas.entity.CompanyPaymentMethodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyPaymentMethodRepository extends JpaRepository<CompanyPaymentMethodEntity, Integer> {
	@Query(
			value = """
     SELECT new app.adi.compas.dto.CompanyPaymentMethodDTO(cp.id, cp.companyId, p.id, p.name, cp.phoneNumbers)
         FROM CompanyPaymentMethodEntity cp
         JOIN PaymentMethodEntity p ON cp.paymentMethodId =p .id
         WHERE cp.companyId = :companyId
    """
	)
	List<CompanyPaymentMethodDTO> retrieveAllCompanyPaymentMethods(Integer companyId);
	
}
