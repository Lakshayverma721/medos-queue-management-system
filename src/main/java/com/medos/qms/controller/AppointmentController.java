package com.medos.qms.controller;

import org.springframework.web.bind.annotation.*;
import com.medos.qms.service.*;
import com.medos.qms.dto.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Object book(@RequestBody @Valid AppointmentRequestDTO dto) {
        return service.bookAppointment(dto);
    }

    @PutMapping("/{id}/status")
    public void updateStatus(@PathVariable Long id,
                             @RequestBody AppointmentStatusUpdateDTO dto) {
        service.updateStatus(id, dto.getStatus());
    }

    @DeleteMapping("/{id}")
    public void cancel(@PathVariable Long id) {
        service.cancelAppointment(id);
    }
}
