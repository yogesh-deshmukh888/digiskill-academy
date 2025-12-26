package com.digiskill.academy.repository;

import com.digiskill.academy.entity.Waitlist;
import com.digiskill.academy.entity.Workshop;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WaitlistRepository extends JpaRepository<Waitlist, Long> {

	boolean existsByEmailAndWorkshop(String email, Workshop workshop);
}
