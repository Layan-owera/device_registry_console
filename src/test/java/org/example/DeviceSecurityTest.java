
package org.example;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DeviceSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void viewerCannotRegisterDevice() throws Exception {

        mockMvc.perform(
                        post("/api/devices")

                                // Simulate a logged-in Viewer
                                .with(user("viewer").roles("VIEWER"))

                                // Include a valid CSRF token
                                .with(csrf())

                                .contentType(MediaType.APPLICATION_JSON)

                                .content("""
                        {
                            "deviceCode": "TEST-001",
                            "deviceName": "Test Device",
                            "deviceType": "RFID"
                        }
                        """)
                )

                // Viewer must receive 403 Forbidden
                .andExpect(status().isForbidden());
    }
}
