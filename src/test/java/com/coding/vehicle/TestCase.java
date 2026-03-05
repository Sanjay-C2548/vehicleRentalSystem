package com.coding.vehicle;

import org.junit.jupiter.api.Assertions;

public class TestCase {
    @org.junit.jupiter.api.Test
    void testForAdd(){
        com.coding.vehicle.Test test = new com.coding.vehicle.Test();
        int added = test.addForTestCase(2,2);
        Assertions.assertEquals(4, added);
    }
}
