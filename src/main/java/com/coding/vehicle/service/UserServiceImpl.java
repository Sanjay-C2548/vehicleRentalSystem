package com.coding.vehicle.service;

import com.coding.vehicle.StatusMsg.StatusMsg;
import com.coding.vehicle.dao.UserRepository;
import com.coding.vehicle.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;
    private static Logger log = Logger.getLogger(VehicleServiceImpl.class.getName());

    public enum ActionType {
        EPAT_ADD("EPAT-ADD-LOCATIONLOCK"),
        EPAT_REMOVE("EPAT-REMOVE-LOCATIONLOCK");

        private final String actionValue;
        private ActionType(String actionValue) {
            this.actionValue = actionValue;
        }
        public String getActionValue() {
            return actionValue;
        }

    }


    @Override
    public User getUserDetails(String userName, String Password) {
        log.info("fetching the userDetials based on userName: "+userName+" and Password: "+Password);
        User userDetails = userRepository.findByUserNameAndPassword(userName, Password);
        return userDetails;
    }

    @Override
    public User registerUserInDB(User userDetails) {
        User userRegistered = null;
        try{
             userRegistered = userRepository.save(userDetails);
            log.info("user got registered in DB: "+userRegistered);
            return userRegistered;
        }catch (Exception e){
            log.info("exception while registering the user: "+e.getMessage());
            return userRegistered;
        }

    }

    @Override
    public String getUserDetailsBasedONUserNameAndPassword(String userName, String password) {

        String add = ActionType.EPAT_ADD.getActionValue();
        String remove = ActionType.EPAT_REMOVE.getActionValue();
        log.info("got from enum add: "+add);
        log.info("got from enum remove: "+remove);

        User userDetails = userRepository.findByUserNameAndPassword(userName, password);
        if (userDetails == null) {
            return null;
        }
        log.info("getting userDetailsBasedOn userName and password :" + userName);
        if (userDetails.getPassword().equals(password)) {
            return StatusMsg.loginSuccess;
        }else{
            return StatusMsg.wrongPassword;
        }
    }
}
