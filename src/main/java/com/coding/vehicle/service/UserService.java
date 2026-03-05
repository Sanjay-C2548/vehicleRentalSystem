package com.coding.vehicle.service;

import com.coding.vehicle.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    public User getUserDetails(String userName, String pho);
    public User registerUserInDB(User userDetails);
    public String getUserDetailsBasedONUserNameAndPassword(String userName, String password);
}
