package app.adi.compas.repository;

import app.adi.compas.entity.GrantProvidedArchivedEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantProvidedArchivedRepository extends JpaRepository<GrantProvidedArchivedEntity, Long> {}
