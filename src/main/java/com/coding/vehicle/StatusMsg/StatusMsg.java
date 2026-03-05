package com.coding.vehicle.StatusMsg;

public interface StatusMsg {
    public static final String userAlreadyExists = "userName is already exists";
    public static final String RegisteredSuccessfully = "Registered Successfully";
    public static final String inValidMobileNumber = "Invalid mobile number";
    public static final String userNameCannotBeEmpty = "userName cannot be empty";
    public static final String ExceptionWhileREgisteringUser = "Exception While Registering User";
    public static final String loginSuccess = "logedIn Successfully";
    public static final String inValidUserNameOrPassword = "invalid user name";
    public static final String wrongPassword = "wrongPassword !enter valid password";

    public static final String enterValidModelName = "please enter valid modelName";
    public static final String failed = "failed";
    public static final String vehicleIsAlreadyTaken = "vehicle Is Already Taken";
    public static final String Success = "vehicle booked successfully";
    public static final String enteredLessAmount = "you have entered less amount for your number of days! please enter correct amount";
    public static final String enteredMoreAmount = "you have entered more amount for your number of days! please enter correct amount";
    public static final String inValidAadharNumber = "please enter valid aadhar number!";
    public static final String cannotExtendVehicle = "Time closed! can't extend your vehicle. If you wants continue your ride please do rebook your vehicle";
    public static final String vehicleIsBooked = "vehicle is booked";
    public static final String vehicelNotFound = "vehicle not found";
    public static final String userIsNotAdmin = "user is not AdminUser";
    public static final String deletedSuccessFully = "user deleted successfully";
    public static final String userNotFoundInSession = "user Details found";
    public static final String vehicleIsPreBooked = "vehicle is already booked on this date please choose any other";
    public static final String BookingCancelledSuccessfully = "your booking is cancelled successfully! your amount will credit to your account shortly";
}
