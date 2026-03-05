package com.coding.vehicle.response;

public class ApiResponse {

    private int statusCode;
    private String msg;
    private String token;

    public ApiResponse(){

    }

    public ApiResponse(int statusCode, String msg) {
        this.statusCode = statusCode;
        this.msg = msg;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "statusCode=" + statusCode +
                ", msg='" + msg + '\'' +
                ", token='" + token + '\'' +
                '}';
    }
}
