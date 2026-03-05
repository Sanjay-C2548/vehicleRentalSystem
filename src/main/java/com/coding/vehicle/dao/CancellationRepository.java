package com.coding.vehicle.dao;

import com.coding.vehicle.entity.CancellationReasons;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CancellationRepository extends JpaRepository<CancellationReasons, Integer> {
}
