package app.adi.compas.repository;

import app.adi.compas.entity.FertilizerTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FertilizerTypeRepository extends JpaRepository<FertilizerTypeEntity, Integer> {
	@Query("""
    SELECT DISTINCT ft
    FROM FertilizerTypeEntity ft
    LEFT JOIN FETCH ft.fertilizers
    ORDER BY ft.id
    """)
	List<FertilizerTypeEntity> findAllWithFertilizers();
}
