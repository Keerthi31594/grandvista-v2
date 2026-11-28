package com.gv.payments.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "gv_payment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GvPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    private Long bookingId;
    private Double amount;
    private String status;
    private String transactionId;
    private LocalDateTime timestamp = LocalDateTime.now();
}