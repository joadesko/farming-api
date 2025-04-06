package app.adi.authorization.repository;

import app.adi.authorization.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
	Optional<AccountEntity> findByUsername(String accountName);
	Optional<AccountEntity> findByUserId(String userId);
}
