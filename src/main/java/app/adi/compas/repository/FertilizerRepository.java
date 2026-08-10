package app.adi.compas.repository;

import app.adi.compas.entity.FertilizerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FertilizerRepository extends JpaRepository<FertilizerEntity, Integer> {
	@Query("""
    SELECT f
    FROM FertilizerEntity f
    JOIN FETCH f.fertilizerType
    """)
	List<FertilizerEntity> findAllWithFertilizerType();
}
