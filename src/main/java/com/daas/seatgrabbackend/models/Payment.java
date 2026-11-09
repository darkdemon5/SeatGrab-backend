package com.daas.seatgrabbackend.models;

import com.daas.seatgrabbackend.enums.PaymentMethod;
import com.daas.seatgrabbackend.enums.PaymentStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {

  @Id private String id;

  private String userId;
  private BigDecimal amount;
  private PaymentMethod payMethod;
  private PaymentStatus paymentStatus;
  private LocalDateTime createdAt;
}
