package app.adi.authorization.repository;

import app.adi.authorization.entity.FertilizerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FertilizerRepository extends JpaRepository<FertilizerEntity, Integer> {}
