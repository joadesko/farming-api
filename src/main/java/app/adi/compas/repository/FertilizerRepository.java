package app.adi.compas.repository;

import app.adi.compas.entity.FertilizerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FertilizerRepository extends JpaRepository<FertilizerEntity, Integer> {}
