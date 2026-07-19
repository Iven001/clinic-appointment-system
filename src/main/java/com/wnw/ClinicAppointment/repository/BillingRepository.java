package com.wnw.ClinicAppointment.repository;

import com.wnw.ClinicAppointment.model.Billing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillingRepository extends JpaRepository<Billing, Long> {
}
