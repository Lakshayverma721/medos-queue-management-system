package com.medos.qms.dto;

import com.medos.qms.enums.AppointmentStatus;

public class AppointmentStatusUpdateDTO {

    private AppointmentStatus status;

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
}
