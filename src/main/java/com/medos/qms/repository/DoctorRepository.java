package com.medos.qms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medos.qms.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
