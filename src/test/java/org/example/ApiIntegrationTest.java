package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ApiIntegrationTest {

    @Autowired
    private RestTestClient restClient;

    @Autowired
    private DeviceRepository2 repo;

    @BeforeEach
    void setUp() {
        repo.deleteAll();
    }

    @Test
    void registerDeviceThroughAPI() {

        RequestDeviceDTO request = new RequestDeviceDTO();

        request.setDeviceCode("CAM-001");
        request.setDeviceName("Gate Camera");
        request.setDeviceType("CAMERA");

        restClient
                .post()
                .uri("/api/devices")
                .body(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(ResponseDeviceDTO.class)
                .value(response -> {
                    assertEquals("CAM-001", response.getDeviceCode());
                    assertEquals("Gate Camera", response.getDeviceName());
                    assertEquals("CAMERA", response.getDeviceType());
                });

        assertEquals(1, repo.count());
    }
}