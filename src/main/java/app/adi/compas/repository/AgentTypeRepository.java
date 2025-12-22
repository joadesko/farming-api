package app.adi.compas.repository;

import app.adi.compas.entity.AgentTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgentTypeRepository extends JpaRepository<AgentTypeEntity, Integer> {}
