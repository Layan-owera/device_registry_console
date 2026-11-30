package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ServiceTest {

    @Autowired
    private DeviceService2 service;

    @Autowired
    private DeviceRepository2 repo;

    @BeforeEach
    void setUp() {
        repo.deleteAll();
    }
    @Test
    void registerDeviceWithDuplicateID() {

        RequestDeviceDTO firstDevice = new RequestDeviceDTO();

        firstDevice.setDeviceCode("RFID-001");
        firstDevice.setDeviceName("Main Gate Reader");
        firstDevice.setDeviceType("RFID");

        service.Saving(firstDevice);


        RequestDeviceDTO secondDevice = new RequestDeviceDTO();

        secondDevice.setDeviceCode("rfid-001");
        secondDevice.setDeviceName("Another Gate Reader");
        secondDevice.setDeviceType("RFID");

        assertThrows(
                IllegalStateException.class,
                () -> service.Saving(secondDevice)
        );

        assertEquals(1, repo.count());
    }
    @Test
    void registerDeviceWithUnsupportedType() {

        RequestDeviceDTO request = new RequestDeviceDTO();

        request.setDeviceCode("TEST-001");
        request.setDeviceName("Test Device");
        request.setDeviceType("LAPTOP");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.Saving(request)
        );

        assertEquals(0, repo.count());
    }

}