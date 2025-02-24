package app.adi.authorization.repository;

import app.adi.authorization.entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<CountryEntity, Integer> {
	Optional<CountryEntity> findCountryByCode(String countryCode);
}
