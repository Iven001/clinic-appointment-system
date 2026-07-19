package com.wnw.ClinicAppointment.repository;

import com.wnw.ClinicAppointment.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
