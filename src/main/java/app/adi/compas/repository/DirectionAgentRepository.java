package app.adi.compas.repository;

import app.adi.compas.dto.DirectionAgentCriteriaDTO;
import app.adi.compas.dto.DirectionAgentDTO;
import app.adi.compas.dto.DirectionAgentPageDTO;
import app.adi.compas.entity.DirectionAgentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DirectionAgentRepository extends JpaRepository<DirectionAgentEntity, String> {
	@Query("SELECT new app.adi.compas.dto.DirectionAgentDTO(usa.directionId, us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, "
			+ "us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, usa.agentTypeId, ac.accountLocked) "
			+ "FROM UserEntity us "
			+ "LEFT JOIN AccountEntity ac ON us.userId = ac.userId "
			+ "JOIN DirectionAgentEntity usa ON us.userId = usa.userId "
			+ "WHERE us.userId = :directionAgentId AND usa.directionId = :directionId")
	DirectionAgentDTO retrieveDirectionAgent(@Param("directionId") Integer directionId, @Param("directionAgentId") String directionAgentId);

	@Query(value =
			"SELECT new app.adi.compas.dto.DirectionAgentPageDTO(usa.directionId, us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, ags.id, ags.name, ac.accountLocked) " +
					"FROM UserEntity us " +
					"LEFT JOIN AccountEntity ac ON us.userId = ac.userId "+
					"JOIN DirectionAgentEntity usa "+
					"ON us.userId = usa.userId "+
					"JOIN AgentTypeEntity ags "+
					"ON usa.agentTypeId = ags.id "+
					"WHERE usa.directionId = :#{#criteria.directionId} "+
					"AND ags.id = COALESCE(:#{#criteria.agentTypeId}, ags.id) ")
	Page<DirectionAgentPageDTO> retrieveAllDirectionAgents(DirectionAgentCriteriaDTO criteria, Pageable pageable);
	
	
	
}