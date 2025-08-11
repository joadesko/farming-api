package app.adi.compas.repository;

import app.adi.compas.dto.AgentCriteriaDTO;
import app.adi.compas.dto.UserAgentDTO;
import app.adi.compas.dto.UserAgentPageDTO;
import app.adi.compas.entity.UserAgentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAgentRepository extends JpaRepository<UserAgentEntity, String> {
	
	@Query(value =
			"SELECT new app.adi.compas.dto.UserAgentDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, usa.agentTypeId) " +
					"FROM UserEntity us " +
					"JOIN UserAgentEntity usa "+
					"ON us.userId = usa.userId "+
					"WHERE us.userId = :agentId "
	)
	UserAgentDTO retrieveAgent(String agentId);
	
	@Query(value =
			"SELECT new app.adi.compas.dto.UserAgentPageDTO(us.userId, us.firstName, us.lastName, us.dateOfBirth, us.placeOfBirth, us.cni, " +
					"us.contact, us.address, us.createdOn, us.createdBy, us.updatedBy, us.lastModified, ags.id, ags.name) " +
					"FROM UserEntity us " +
					"JOIN UserAgentEntity usa "+
					"ON us.userId = usa.userId "+
					"JOIN AgentTypeEntity ags "+
					"ON usa.agentTypeId = ags.id "+
					"WHERE ags.id = COALESCE(:#{#agentCriteriaDTO.agentTypeId}, ags.id) ")
	Page<UserAgentPageDTO> retrieveAllAgents(AgentCriteriaDTO agentCriteriaDTO, Pageable pageable);
	
	
}