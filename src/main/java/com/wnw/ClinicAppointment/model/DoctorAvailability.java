package com.wnw.ClinicAppointment.model;

import com.wnw.ClinicAppointment.enums.DayOfWeek;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "doctor_availabilities")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorAvailability extends Auditable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_avail_id")
    private Long doctorAvailId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Profile doctorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "day_of_week", nullable = false)
    private DayOfWeek dayOfWeek;

    @Column(name = "slot_start_time", nullable = false)
    private LocalDateTime slotStartTime;

    @Column(name = "slot_end_time", nullable = false)
    private LocalDateTime slotEndTime;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;
}
