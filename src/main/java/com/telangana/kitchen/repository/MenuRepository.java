package com.telangana.kitchen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telangana.kitchen.model.MenuItem;

@Repository
public interface MenuRepository extends JpaRepository<MenuItem, Long> {
}