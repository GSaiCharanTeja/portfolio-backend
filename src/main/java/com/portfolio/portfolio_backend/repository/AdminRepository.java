package com.portfolio.portfolio_backend.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portfolio.portfolio_backend.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long>{
	Optional<Admin> findByUsername(String username);
}
