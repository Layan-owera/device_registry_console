package org.example;

public class ResponseDeviceDTO {

        private String deviceCode;
        private String deviceName;
        private String deviceType;

        public ResponseDeviceDTO(String deviceCode, String deviceName, String deviceType) {
            this.deviceCode = deviceCode;
            this.deviceName = deviceName;
            this.deviceType = deviceType;
        }

        public String getDeviceCode() {
            return deviceCode;
        }

        public String getDeviceName() {
            return deviceName;
        }

        public String getDeviceType() {
            return deviceType;
        }

}
