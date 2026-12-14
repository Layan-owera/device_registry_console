package org.example;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class DeviceController {
   /* private static final Logger log =
            LoggerFactory.getLogger(MyApplication.class);*/
    private final DeviceService2 service;
    public  DeviceController(DeviceService2 service){
        this.service=service;
    }

    @PostMapping("/api/devices")
    public ResponseEntity<?> RegisterValidDevice ( @Valid @RequestBody RequestDeviceDTO requestDevice , BindingResult bindingResult){

   if (bindingResult.hasErrors()){
       List<FieldError> result=bindingResult.getFieldErrors();
       List<String> errors = new ArrayList<>();

       for(int i =0 ;i<result.size();i++){
           errors.add(
                   "Field: " + result.get(i).getField()
                           + " - Message: " + result.get(i).getDefaultMessage()
           );
       }
       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
   }


        ResponseDeviceDTO responseDevice = service.Saving(requestDevice);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDevice);
    }
    @GetMapping("/api/devices")
    public ResponseEntity<List<ResponseDeviceDTO>> Listing() {

        List<ResponseDeviceDTO> list = service.Listing();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(list);
    }
    @GetMapping("/api/devices/{id}")
    public ResponseEntity<ResponseDeviceDTO> search(@PathVariable String id) {

        Optional<ResponseDeviceDTO> result = service.search(id);

        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }

        return ResponseEntity.notFound().build();
    }

}
