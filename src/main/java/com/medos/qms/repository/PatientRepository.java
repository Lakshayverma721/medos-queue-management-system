package com.medos.qms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medos.qms.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByPhone(String phone);
}
