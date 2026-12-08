package com.restorant_springdemo.restorant.repo;

import com.restorant_springdemo.restorant.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails,Long> {
}
