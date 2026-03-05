package com.coding.vehicle.dao;

import com.coding.vehicle.entity.Vehicle;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    List<Vehicle> findByModel(String model);
    Vehicle findByvehicleId(int vehicleId);
    Vehicle findByvehicleNum(String vehicleNum);
    @Query("SELECT v.model FROM Vehicle v WHERE v.model LIKE CONCAT('%', :modelName, '%') AND v.availability = 'yes'")
    List<String> findVehicleByModelAutoSuggestion(@Param("modelName") String modelName, Pageable pageable);

}
