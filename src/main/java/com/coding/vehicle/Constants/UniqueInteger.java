package com.coding.vehicle.Constants;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.concurrent.atomic.AtomicInteger;

public class UniqueInteger {


   static AtomicInteger atomicInteger = new AtomicInteger();
    public static int generateUniqueInteger(){
        return atomicInteger.incrementAndGet();
    }


}
