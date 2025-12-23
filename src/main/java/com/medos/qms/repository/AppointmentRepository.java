package com.medos.qms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medos.qms.entity.*;
import com.medos.qms.enums.AppointmentStatus;
import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    int countByDoctorAndAppointmentDate(Doctor doctor, LocalDate date);

    List<Appointment> findByDoctorAndAppointmentDateOrderByQueueNumber(
            Doctor doctor, LocalDate date);

    boolean existsByPatientAndDoctorAndAppointmentDateAndStatusIn(
            Patient patient, Doctor doctor, LocalDate date, List<AppointmentStatus> status);
}
