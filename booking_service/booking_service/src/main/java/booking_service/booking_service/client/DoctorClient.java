package booking_service.booking_service.client;

import com.doctor_service.entity.Doctor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "doctor-service", url = "http://localhost:8080/api/v1/doctor")
public interface DoctorClient {
    @GetMapping("/getdoctorbyid")
    Doctor getDoctorById(@RequestParam("id") long id);
}
