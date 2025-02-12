package app.adi.authorization.repository;

import app.adi.authorization.entity.FertilizerTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FertilizerTypeRepository extends JpaRepository<FertilizerTypeEntity, Integer> {}
