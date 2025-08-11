package app.adi.compas.repository;

import app.adi.compas.dto.CompanyServicePointDTO;
import app.adi.compas.entity.CompanyServicePointEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyServicePointRepository extends JpaRepository<CompanyServicePointEntity, Integer> {
	@Query(value =
			"SELECT new app.adi.compas.dto.CompanyServicePointDTO(csp.id, csp.companyId, csp.name, csp.contact, csp.address) " +
					"FROM CompanyServicePointEntity csp " +
					"WHERE csp.companyId = :companyId")
	Page<CompanyServicePointDTO> retrieveAllCompanyServicePoints(Integer companyId, Pageable pageable);
}
