CREATE TABLE devices (
                         device_code VARCHAR(50) NOT NULL,
                         device_name VARCHAR(100) NOT NULL,
                         device_type VARCHAR(30) NOT NULL,

                         CONSTRAINT pk_devices PRIMARY KEY (device_code),
                         CONSTRAINT uq_device_code UNIQUE (device_code)
);