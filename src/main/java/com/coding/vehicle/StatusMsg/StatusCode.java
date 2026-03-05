package com.coding.vehicle.StatusMsg;

import java.security.PublicKey;

public interface StatusCode {

    public static final int userAlreadyExists = 4001;
    public static final int logedInsuccess = 2001;
    public static final int Success = 6000;

    public static final int RegisteredSuccessfully = 2000;
    public static final int ExceptionWhileREgisteringUser = 4000;
    public static final int inValidMobileNumber = 4002;
    public static final int userNameCannotBeEmpty = 4003;
    public static final int inValidUserNameOrPassword = 4004;
    public static final int wrongPassword = 4005;
    public static final int enterValidModelName = 4006;
    public static final int failed = 4007;
    public static final int vehicleIsAlreadyTaken = 4008;
    public static final int lessAmount = 4009;
    public static final int moreAmount = 4010;
    public static final int inVaildAadharNumber = 4012;
    public static final int vehicelListNotFound = 4013;
    public static final int cannotExtendVehicle = 4014;
    public static final int vehicleIsBooked = 4015;
    public static final int vehicelNotFound = 4016;
    public static final int userIsNotAdmin = 4017;
    public static final int userNotFoundInSession = 4018;

    public static final int vehicleIsPreBooked = 4019;
    public static final int BookingCancelledSuccessfully = 4020;
    public static final int RecordFoundSuccessfully = 2002;
    public static final int NoRecordFound = 4021;



}
