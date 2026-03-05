package com.coding.vehicle.controller;

import com.coding.vehicle.Constants.TokenUtil;
import com.coding.vehicle.Constants.UniqueInteger;
import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.StatusMsg.StatusMsg;
import com.coding.vehicle.entity.User;
import com.coding.vehicle.response.ApiResponse;
import com.coding.vehicle.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.util.logging.Logger;
@SessionAttributes("userDetail")
@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;
    private static Logger log = Logger.getLogger(UserController.class.getName());

    @RequestMapping("/loginForm")
    public ModelAndView loginForm(){
        return new ModelAndView("logInForm");
    }
    @RequestMapping("/registrationForm")
    public ModelAndView registrationForm(){
        return new ModelAndView("registerForm");
    }

@PostMapping("/registration")
    public ResponseEntity<ApiResponse> registration(@RequestBody User userDetails){
    log.info("entered to register the user: "+userDetails );
    ApiResponse response = null;
    if(userDetails.getUserName() != null) {
        if(userDetails.getPhno().length() <= 10){
            User userDetail = userService.getUserDetails(userDetails.getUserName(), userDetails.getPhno());
            if (userDetail == null) {
                User registered = userService.registerUserInDB(userDetails);
                if(registered != null){
                    response = new ApiResponse(StatusCode.RegisteredSuccessfully, StatusMsg.RegisteredSuccessfully);
                    return new ResponseEntity<>(response, HttpStatus.OK);
                }else{
                    response = new ApiResponse(StatusCode.ExceptionWhileREgisteringUser, StatusMsg.ExceptionWhileREgisteringUser);
                    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
                }
            } else {
                response = new ApiResponse(StatusCode.userAlreadyExists, StatusMsg.userAlreadyExists);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        }else{
            response = new ApiResponse(StatusCode.inValidMobileNumber, StatusMsg.inValidMobileNumber);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        }
        else{
        response = new ApiResponse(StatusCode.userNameCannotBeEmpty, StatusMsg.userNameCannotBeEmpty);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestParam String userName, @RequestParam String password, HttpSession session){

        log.info("entered into login api for the userName: "+userName);
        int unique = UniqueInteger.generateUniqueInteger();
        log.info("unique integer: "+unique);
        ApiResponse response = null;
        String userDetails = userService.getUserDetailsBasedONUserNameAndPassword(userName, password);

        if(userDetails == null){
            response = new ApiResponse(StatusCode.inValidUserNameOrPassword,StatusMsg.inValidUserNameOrPassword);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        } else if (userDetails.equals(StatusMsg.wrongPassword)){
            response = new ApiResponse(StatusCode.wrongPassword,StatusMsg.wrongPassword);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        } else  {
            String token = TokenUtil.generateToken(userName);
            User userDetail = userService.getUserDetails(userName, password);
            session.setAttribute("userDetail",userDetail);
            log.info("UserDetail set in session: " + userDetail);
            response = new ApiResponse(StatusCode.logedInsuccess,StatusMsg.loginSuccess);
            response.setToken(token);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
    }
}
