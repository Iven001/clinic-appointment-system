package com.wnw.ClinicAppointment.repository;

import com.wnw.ClinicAppointment.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,
        Long> {
}
