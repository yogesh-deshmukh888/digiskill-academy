package com.digiskill.academy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digiskill.academy.entity.Registration;
import com.digiskill.academy.entity.Workshop;

public interface RegistrationRepository extends JpaRepository<Registration, String> {

	boolean existsByEmailAndWorkshop(String email, Workshop workshop);}