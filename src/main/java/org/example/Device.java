

package org.example;

import jakarta.persistence.*;

    @Entity
    @Table(name = "devices")
    public class Device {

        @Column(name = "device_name", nullable = false, length = 100)
        private String name;

        @Column(name = "device_type", nullable = false, length = 30)
        private String type;

        @Id
        @Column(name = "device_code", nullable = false, length = 50)
        private String ID;


        public Device() {

        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }