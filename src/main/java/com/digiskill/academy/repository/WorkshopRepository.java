package com.digiskill.academy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digiskill.academy.entity.Workshop;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {}