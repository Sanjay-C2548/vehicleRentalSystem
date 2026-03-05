package com.coding.vehicle;

import com.coding.vehicle.entity.SingleTon;
import com.coding.vehicle.pojo.GetSubscriberTicketOutput;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class Test {

    public static void main(String[] args) throws JsonProcessingException, InterruptedException {
        String test = "{\"GetSubscriberTicketWF_Output\":{\"errorNo\":\"0\",\"errorMessage\":\"1\",\"transactionId\":\"2025020116041378\",\"ListOfGetsubscriberticketsio\":{\"Account\":{\"UserId\":\"102396131468\",\"CustomerNumber\":\"102396131468\",\"ListOfServiceRequest\":{\"ServiceRequest\":[{\"Category\":\"Service Complaint (THD)\",\"ETR\":\"02/01/2025 16:00:00\",\"Description\":\"Contact customer care\\\\nSynthetic test result: {id: 9406C211-7EF9-4491-8B01-645F57C37CD6, result: {group: , status: Good, average_packetloss: 0, average_latency: 26, failedips: \\\"\\\"}}\",\"Priority\":\"Low\",\"SRNumber\":\"SR10274215295964\",\"Status\":\"Closed\",\"Nature\":\"CX Up_Port Up_Unable To Browse\",\"Created\":\"01/31/2025 21:38:35\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Request (DEP)\",\"ETR\":\"02/02/2025 18:18:01\",\"Description\":\"324, 11th Main Rd, JC Nagar, Kurubarahalli, Basaveshwar Nagar, Bengaluru, Karnataka 560079, India, Default_Rajaji Nagar, Default, Rajaji Nagar, 560079\",\"Priority\":\"Very Low\",\"SRNumber\":\"SR10274213489744\",\"Status\":\"Assigned\",\"Nature\":\"External Shifting - Ret To Ret\",\"Created\":\"01/31/2025 18:18:01\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Complaint (FR)\",\"ETR\":\"11/07/2024 19:30:00\",\"Description\":\"cust stated his unable to browse internet kindly check and do needful\",\"Priority\":\"Low\",\"SRNumber\":\"SR10273287202883\",\"Status\":\"Permanently Closed\",\"Nature\":\"CX Up_Port Down_Port Fwd\",\"Created\":\"11/06/2024 18:17:04\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Request (Backend)\",\"ETR\":\"\",\"Description\":\"Cust stated he need premium 6+1\",\"Priority\":\"Medium\",\"SRNumber\":\"SR10273287202581\",\"Status\":\"Permanently Closed\",\"Nature\":\"Upgrade FT to FT\",\"Created\":\"11/06/2024 18:14:25\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Complaint (THD)\",\"ETR\":\"09/12/2024 19:00:00\",\"Description\":\"Very slow internet\",\"Priority\":\"Very Low\",\"SRNumber\":\"SR10272660253834\",\"Status\":\"Permanently Closed\",\"Nature\":\"Slow Speed - Wifi\",\"Created\":\"09/11/2024 20:46:58\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Complaint (THD)\",\"ETR\":\"08/04/2024 15:00:00\",\"Description\":\"Internet is very slow.\",\"Priority\":\"Low\",\"SRNumber\":\"SR10272234536294\",\"Status\":\"Permanently Closed\",\"Nature\":\"Slow Speed - Wifi\",\"Created\":\"08/03/2024 22:37:37\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Complaint (THD)\",\"ETR\":\"\",\"Description\":\"No Internet\",\"Priority\":\"Low\",\"SRNumber\":\"SR10271983917944\",\"Status\":\"Permanently Closed\",\"Nature\":\"CX Up_Port Up_Unable To Browse\",\"Created\":\"07/11/2024 16:24:22\",\"FollowUpCount\":\"0\"},{\"Category\":\"Service Complaint (THD)\",\"ETR\":\"06/26/2024 19:00:00\",\"Description\":\"Internet is very slow and itâ s not working.\",\"Priority\":\"Low\",\"SRNumber\":\"SR10271811986124\",\"Status\":\"Permanently Closed\",\"Nature\":\"CX Up_Port Up_Unable To Browse\",\"Created\":\"06/26/2024 09:41:23\",\"FollowUpCount\":\"0\"}]}}}}}";
        ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        Object result =  mapper.readValue(test, Object.class);

        SingleTon.getInstance().msg();
//        Runnable r1 = new Runnable() {
//            @Override
//            public void run() {
//                SingleTon.getInstance().msg();
//            }
//        };
        Runnable task = () ->{
            SingleTon.getInstance().msg();
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        Thread.sleep(4000);
        t2.start();
        t3.start();


    }
    public int addForTestCase(int a, int b){
        return a+b;
    }
}
