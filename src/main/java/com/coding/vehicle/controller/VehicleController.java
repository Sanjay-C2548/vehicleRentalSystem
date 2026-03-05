package com.coding.vehicle.controller;


import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.StatusMsg.StatusMsg;
import com.coding.vehicle.entity.User;
import com.coding.vehicle.entity.Vehicle;
import com.coding.vehicle.response.ApiResponse;
import com.coding.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/vehicleSystem")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    private static Logger log = Logger.getLogger(VehicleController.class.getName());
    @PostMapping("/addVehicle")
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle){
        log.info("entered into addvehicle controller");
       Vehicle addedVehicle = vehicleService.addNewVehicle(vehicle);
        return ResponseEntity.ok(addedVehicle);
    }
    @GetMapping("/getVehicleList")
    public ResponseEntity<List<Vehicle>> getVehicleList(){
        log.info("entered into get vehicle list controller");
        Vehicle vehicle = null;
        List<Vehicle> vehicleList = vehicleService.getVehicleList();
        if(vehicleList.isEmpty()){
            return ResponseEntity.status(StatusCode.vehicelListNotFound).build();
        }else{
            return ResponseEntity.ok(vehicleList);
        }

    }

    @GetMapping("/getVehicleByModelName")
    public ResponseEntity<Map<Integer, List<Vehicle>>> getVehilceByModelName(@RequestParam String modelName){

        Map<Integer ,List<Vehicle>> vehicelMap = new HashMap<>();
        List<Vehicle> modelList = vehicleService.getVehicleListBasedOnModelName(modelName);
        if(modelList != null){
            vehicelMap.put(StatusCode.RecordFoundSuccessfully, modelList);
        }else{
            vehicelMap.put(StatusCode.NoRecordFound, null);
        }
        return ResponseEntity.ok(vehicelMap);

    }
    @DeleteMapping("/deleteVehicle")
    public ApiResponse deleteVehicle(@RequestBody Vehicle vehicle, HttpSession session){

        User userDetails = (User) session.getAttribute("userDetail");
        int status = vehicleService.deleteVehicel(vehicle, userDetails);
        if(status == StatusCode.vehicleIsBooked){
            return new ApiResponse(StatusCode.vehicleIsBooked, StatusMsg.vehicleIsBooked);
        } else if (status == StatusCode.vehicelNotFound) {
            return new ApiResponse(StatusCode.vehicelNotFound, StatusMsg.vehicelNotFound);
        } else if (status == StatusCode.userIsNotAdmin) {
            return new ApiResponse(StatusCode.userIsNotAdmin, StatusMsg.userIsNotAdmin);
        } else if (status == StatusCode.failed) {
            return new ApiResponse(StatusCode.failed, StatusMsg.failed);
        } else if (status == StatusCode.userNotFoundInSession) {
            return new ApiResponse(StatusCode.userNotFoundInSession, StatusMsg.userNotFoundInSession);
        } else {
            return new ApiResponse(StatusCode.Success, StatusMsg.deletedSuccessFully);
        }

    }
    @GetMapping("/getVehicleAutoSuggestionByModelName")
    public ResponseEntity<Map<Integer, List<String >>> searchVehicleByModel(@RequestParam String modelName){

        Map<Integer, List<String>> modelList = vehicleService.getVehicelByModel(modelName);
        return ResponseEntity.ok(modelList);
    }
}
