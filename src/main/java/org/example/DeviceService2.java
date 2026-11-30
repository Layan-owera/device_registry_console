package org.example;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class DeviceService2 {

    private final DeviceRepository2 repo;

public  DeviceService2( DeviceRepository2 repo){
    this.repo=repo;

}
    public boolean existID(String id) {
        return repo.existsByIDIgnoreCase(id);
    }
public boolean validType(String type){

    return type != null &&
            (type.equalsIgnoreCase("RFID")
                    || type.equalsIgnoreCase("IO")
                    || type.equalsIgnoreCase("CAMERA"));
}
public ResponseDeviceDTO Saving(RequestDeviceDTO requestDevice){
    if (existID(requestDevice.getDeviceCode())){
        throw new IllegalStateException(
                "Device code already exists.");
    }
    if (!validType(requestDevice.getDeviceType())) {
        throw new IllegalArgumentException("Invalid device type. Allowed types are RFID, IO, CAMERA.");
    }
    Device device = new Device();

    device.setID(requestDevice.getDeviceCode());
    device.setName(requestDevice.getDeviceName());
    device.setType(requestDevice.getDeviceType());
    Device saved = repo.save(device);

    return new ResponseDeviceDTO(
            saved.getID(),
            saved.getName(),
            saved.getType()
    );
}
    public List<ResponseDeviceDTO> Listing() {

        List<Device> devices = repo.findAll();

        List<ResponseDeviceDTO> responses = new ArrayList<>();

        for (int i = 0; i < devices.size(); i++) {

            Device device = devices.get(i);

            ResponseDeviceDTO response = new ResponseDeviceDTO(
                    device.getID(),
                    device.getName(),
                    device.getType()
            );

            responses.add(response);
        }

        return responses;
    }
    public Optional<ResponseDeviceDTO> search(String id) {

        Optional<Device> result = repo.findById(id);

        if (result.isPresent()) {

            Device device = result.get();

            ResponseDeviceDTO response = new ResponseDeviceDTO(
                    device.getID(),
                    device.getName(),
                    device.getType()
            );

            return Optional.of(response);
        }

        return Optional.empty();
    }
}
