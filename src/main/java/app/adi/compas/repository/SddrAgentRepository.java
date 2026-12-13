package app.adi.compas.repository;

import app.adi.compas.dto.SddrAgentCriteriaDTO;
import app.adi.compas.dto.SddrAgentDTO;
import app.adi.compas.dto.SddrAgentPageDTO;
import app.adi.compas.entity.SddrAgentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SddrAgentRepository extends JpaRepository<SddrAgentEntity, String> {
	@Query("SELECT new app.adi.compas.dto.SddrAgentDTO(sa.sddrId, us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, "
			+ "us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, sa.agentTypeId, ac.accountLocked) "
			+ "FROM UserEntity us "
			+ "LEFT JOIN AccountEntity ac ON us.userId = ac.userId "
			+ "JOIN SddrAgentEntity sa ON us.userId = sa.userId "
			+ "WHERE us.userId = :agentId AND sa.sddrId = :sddrId")
	SddrAgentDTO retrieveSddrAgent(@Param("sddrId") Integer sddrId, @Param("agentId") String agentId);

	@Query("SELECT new app.adi.compas.dto.SddrAgentPageDTO(sa.sddrId, us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, "
			+ "us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, at.id, at.name, ac.accountLocked) "
			+ "FROM UserEntity us "
			+ "LEFT JOIN AccountEntity ac ON us.userId = ac.userId "
			+ "JOIN SddrAgentEntity sa ON us.userId = sa.userId "
			+ "JOIN AgentTypeEntity at ON sa.agentTypeId = at.id "
			+ "WHERE sa.sddrId = :#{#criteria.sddrId} "
			+ "AND at.id = COALESCE(:#{#criteria.agentTypeId}, at.id)")
	Page<SddrAgentPageDTO> retrieveAllSddrAgents(SddrAgentCriteriaDTO criteria, Pageable pageable);
}