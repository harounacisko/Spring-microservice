package com.example.demo.dao;

import com.example.demo.model.Depot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepotRepository extends JpaRepository<Depot,Long> {
}
