package booking_service.booking_service.controller;

import booking_service.booking_service.Dto.BookingEvent;
import booking_service.booking_service.client.DoctorClient;
import booking_service.booking_service.client.PatientClient;
import booking_service.booking_service.entity.BookingConfirmation;
import booking_service.booking_service.kafkaProducer.KafkaProducerService;
import booking_service.booking_service.repository.BookingConfirmationRepository;
import com.doctor_service.entity.Doctor;
import com.doctor_service.entity.DoctorAppointmentSchedule;
import com.doctor_service.entity.TimeSlots;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import patient_service.entity.Patient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {

    @Autowired
    private DoctorClient doctorClient;

    @Autowired
    private PatientClient patientClient;

    @Autowired
    private BookingConfirmationRepository bookingConfirmationRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;


    // Example: http://localhost:8085/api/v1/book/getdoctor?doctorId=1&patientId=1
    @GetMapping("/book")
    public long bookAppointment(
            @RequestParam Long doctorId,
            @RequestParam Long patientId,
            @RequestParam LocalDate date,
            @RequestParam LocalTime time,
            @RequestParam String clinicName,
            @RequestParam float amount



    ) {
        Patient p = patientClient.getPatientById(patientId);
        Doctor d = doctorClient.getDoctorById(doctorId);

        BookingConfirmation bookingConfirmation = new BookingConfirmation();
        bookingConfirmation.setDoctorName(d.getName());
        List<DoctorAppointmentSchedule> appointmentSchedules = d.getAppointmentSchedules();
        for(DoctorAppointmentSchedule app:appointmentSchedules){
            LocalDate localDate = app.getDate();
            if(localDate.isEqual(date)) {
                List<TimeSlots> timeSlots = app.getTimeSlots();
                for (TimeSlots t : timeSlots) {
                    if(t.getTime().equals(time)){
                        bookingConfirmation.setDate(date);
                        bookingConfirmation.setTime(time);
                        bookingConfirmation.setPatientName(p.getName());
                        bookingConfirmation.setAmount(amount);
                        bookingConfirmation.setClinicName(clinicName);

                    }
                }
            }
        }
        BookingConfirmation savedBookingComfirmation = bookingConfirmationRepository.save(bookingConfirmation);
        // Create Kafka Event
        BookingEvent event = new BookingEvent();
        event.setBookingId(savedBookingComfirmation.getId());
        event.setDoctorName(savedBookingComfirmation.getDoctorName());
        event.setPatientName(savedBookingComfirmation.getPatientName());
        event.setDate(savedBookingComfirmation.getDate());
        event.setTime(savedBookingComfirmation.getTime());
        event.setAmount(savedBookingComfirmation.getAmount());

// Send event to Kafka
        kafkaProducerService.sendBookingEvent(event);
        return savedBookingComfirmation.getId();

    }

  @GetMapping("/getBookingById")
    public BookingConfirmation getBookingById(@RequestParam long bookingId){
        return bookingConfirmationRepository.findById(bookingId).get();
  }
  
  //once payment get successfull it should update booking table
    
    @PutMapping("/update_booking")
    public String updateBookingStatus(@RequestParam long bookingId){
        bookingConfirmationRepository.findById(bookingId).get();
        BookingConfirmation booking = bookingConfirmationRepository.findById(bookingId).get();
        booking.setStatus(true);
        bookingConfirmationRepository.save(booking);
        return "updated";
    }

}