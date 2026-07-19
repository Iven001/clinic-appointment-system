package com.wnw.ClinicAppointment.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "medical_records")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MedicalRecord extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medical_record_id")
    private Long medicalRecordId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Profile patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Profile doctor;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id", unique = true)
    private Appointment appointment;

    @Column(name = "diagnosis", nullable = false)
    private String diagnosis;

    @Column(name = "treatment")
    private String treatment;

    @Column(name = "tooth_number")
    private String toothNumber;

    @Column(name = "prescription", columnDefinition = "TEXT")
    private String prescription;

    @Column(name = "next_visit_date")
    private LocalDate nextVisitDate;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
