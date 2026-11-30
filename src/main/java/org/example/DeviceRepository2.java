package org.example;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DeviceRepository2  extends JpaRepository<Device,String> {

    boolean existsByIDIgnoreCase(String ID);

}
