package org.example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface DeviceRepository2  extends JpaRepository<Device,String> {

    boolean existsByIDIgnoreCase(String ID);
    List<Device> findByTypeIgnoreCase(String type);


}
