package com.wnw.ClinicAppointment.model;

import com.wnw.ClinicAppointment.enums.PaymentMethod;
import com.wnw.ClinicAppointment.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "billings")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Billing extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "billing_id")
    private Long billingId;

    private Long appointmentId;

    @Column(name = "opd_fee", nullable = false)
    private BigDecimal opdFee;

    @Column(name = "treatment_fee", nullable = false)
    private BigDecimal treatmentFee = BigDecimal.ZERO;

    @Column(name = "medication_fee", nullable = false)
    private BigDecimal medicationFee = BigDecimal.ZERO;

    @Column(name = "total", nullable = false)
    private BigDecimal total = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method")
    private PaymentMethod paymentMethod;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;
}
