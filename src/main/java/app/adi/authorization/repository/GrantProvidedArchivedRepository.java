package app.adi.authorization.repository;

import app.adi.authorization.entity.GrantProvidedArchivedEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantProvidedArchivedRepository extends JpaRepository<GrantProvidedArchivedEntity, Long> {}
