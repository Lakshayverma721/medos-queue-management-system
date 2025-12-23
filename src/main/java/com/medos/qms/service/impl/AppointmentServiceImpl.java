package com.medos.qms.service.impl;

import com.medos.qms.service.*;
import com.medos.qms.dto.*;
import com.medos.qms.entity.*;
import com.medos.qms.enums.*;
import com.medos.qms.repository.*;
import com.medos.qms.exception.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepo,
                                  DoctorRepository doctorRepo,
                                  PatientRepository patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    @Transactional
    public Appointment bookAppointment(AppointmentRequestDTO dto) {

        Doctor doctor = doctorRepo.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Patient patient = patientRepo.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        if (dto.getAppointmentTime().isBefore(doctor.getWorkingHoursStart())
                || dto.getAppointmentTime().isAfter(doctor.getWorkingHoursEnd())) {
            throw new BusinessException("Appointment outside doctor's working hours");
        }

        if (appointmentRepo.existsByPatientAndDoctorAndAppointmentDateAndStatusIn(
                patient, doctor, dto.getAppointmentDate(),
                List.of(AppointmentStatus.WAITING, AppointmentStatus.IN_CONSULTATION))) {
            throw new BusinessException("Patient already has an active appointment");
        }

        int queue = appointmentRepo.countByDoctorAndAppointmentDate(
                doctor, dto.getAppointmentDate()) + 1;

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setAppointmentTime(dto.getAppointmentTime());
        appointment.setQueueNumber(queue);
        appointment.setStatus(AppointmentStatus.WAITING);

        return appointmentRepo.save(appointment);
    }

    public void updateStatus(Long id, AppointmentStatus status) {
        Appointment appointment = appointmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
        appointment.setStatus(status);
        appointmentRepo.save(appointment);
    }

    @Transactional
    public void cancelAppointment(Long id) {

        Appointment appointment = appointmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepo.save(appointment);

        int q = 1;
        for (Appointment a : appointmentRepo.findByDoctorAndAppointmentDateOrderByQueueNumber(
                appointment.getDoctor(), appointment.getAppointmentDate())) {
            if (a.getStatus() != AppointmentStatus.CANCELLED) {
                a.setQueueNumber(q++);
            }
        }
    }
}
