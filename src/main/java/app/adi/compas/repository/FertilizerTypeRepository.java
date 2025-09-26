package app.adi.compas.repository;

import app.adi.compas.entity.FertilizerTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FertilizerTypeRepository extends JpaRepository<FertilizerTypeEntity, Integer> {}
