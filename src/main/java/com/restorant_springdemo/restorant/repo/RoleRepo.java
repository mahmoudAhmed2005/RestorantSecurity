package com.restorant_springdemo.restorant.repo;

import com.restorant_springdemo.restorant.model.enams.RoleCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restorant_springdemo.restorant.model.Role;
import java.util.Optional;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {

    Optional<Role> findByCode(RoleCode code);

}
