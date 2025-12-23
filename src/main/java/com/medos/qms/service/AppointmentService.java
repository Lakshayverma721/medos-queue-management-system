package com.medos.qms.service;

import com.medos.qms.dto.AppointmentRequestDTO;
import com.medos.qms.enums.AppointmentStatus;
import com.medos.qms.entity.Appointment;

public interface AppointmentService {
    Appointment bookAppointment(AppointmentRequestDTO dto);
    void updateStatus(Long id, AppointmentStatus status);
    void cancelAppointment(Long id);
}
