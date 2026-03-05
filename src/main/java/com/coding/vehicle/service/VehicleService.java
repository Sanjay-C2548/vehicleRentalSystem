package com.coding.vehicle.service;

import com.coding.vehicle.entity.User;
import com.coding.vehicle.entity.Vehicle;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface VehicleService {

    public Vehicle addNewVehicle(Vehicle vehicle);
    public List<Vehicle> getVehicleList ();

    public List<Vehicle> getVehicleListBasedOnModelName(String modelName);

    public int deleteVehicel(Vehicle vehicle, User user);
    public Map<Integer,List<String>> getVehicelByModel(String modelName);
}
