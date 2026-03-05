package com.coding.vehicle.service;

import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.dao.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VehicleServiceImplTest {

    @Mock
    private VehicleRepository vehicleRepository;
    @InjectMocks
    private VehicleServiceImpl vehicleService;
    @Mock
    private Logger log;

    @Test
    void getVehicleModelTest(){
        String modelName = "D";
        Pageable limit = (Pageable) PageRequest.of(0, 10);

        List<String> listOfName = Arrays.asList("Duke","Discover150");
        when(vehicleRepository.findVehicleByModelAutoSuggestion(modelName, limit)).thenReturn(listOfName);

        Map<Integer, List<String>> result = vehicleService.getVehicelByModel(modelName);
        assertTrue(result.containsKey(StatusCode.RecordFoundSuccessfully));
        assertEquals(listOfName, result.get(StatusCode.RecordFoundSuccessfully));
    }
    @Test
    void getVehicleWhenModelNotFound(){
        String modelName = "J";
        Pageable limit = PageRequest.of(0, 10);
        List<String> emptyList = new ArrayList<>();
        when(vehicleRepository.findVehicleByModelAutoSuggestion(modelName, limit)).thenReturn(emptyList);
        Map<Integer, List<String>> result = vehicleService.getVehicelByModel(modelName);
        assertTrue(result.containsKey(StatusCode.NoRecordFound));
        assertNull(result.get(StatusCode.NoRecordFound));
    }
}
