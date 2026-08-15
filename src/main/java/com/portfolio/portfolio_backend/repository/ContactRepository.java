package com.portfolio.portfolio_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portfolio.portfolio_backend.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long>{

}
