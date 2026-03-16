package booking_service.booking_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import patient_service.entity.Patient;

@FeignClient(name = "patient-service", url = "http://localhost:8081/api/v1/patient")
public interface PatientClient {
    @GetMapping("/getpatientbyid")
    public Patient getPatientById(@RequestParam long id);
}
