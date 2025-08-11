package app.adi.compas.repository;

import app.adi.compas.entity.SecurityFunctionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Set;

@Repository
public interface SecurityFunctionRepository extends JpaRepository<SecurityFunctionEntity, Integer> {
	SecurityFunctionEntity findByRole(String roleName);
	Set<SecurityFunctionEntity> findByRoleIn(Collection<String> roles);
	
}
