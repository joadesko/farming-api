package app.adi.compas.repository;

import app.adi.compas.entity.DirectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DirectionRepository extends JpaRepository<DirectionEntity, Integer> {
	
	@Query(value =
			"SELECT  dir " +
					"FROM DirectionEntity dir " +
					"JOIN  DirectionUserEntity du ON du.directionId = dir.id " +
					"WHERE du.userId = :userId")
	Optional<DirectionEntity> retrieveDirection(String userId);
}
