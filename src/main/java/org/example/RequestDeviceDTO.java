package org.example;

import jakarta.validation.constraints.NotBlank;

public class RequestDeviceDTO {

    @NotBlank(message = "Device code cannot be empty or contain only spaces. Please enter a valid device code.")
    private String deviceCode;

    @NotBlank(message = "Device name cannot be empty or contain only spaces. Please enter the device name.")
    private String deviceName;

    @NotBlank(message = "Device type cannot be empty or contain only spaces. Please enter a device type (RFID, IO, or CAMERA).")
    private String deviceType;


    public String getDeviceCode() {
        return deviceCode;
    }

    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }
}