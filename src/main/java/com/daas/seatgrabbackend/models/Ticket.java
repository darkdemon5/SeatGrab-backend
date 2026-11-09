package com.daas.seatgrabbackend.models;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {

  @Id private String id;

  private String bookingId;
  private List<String> seatNumber;
  private String status;
  private LocalDateTime createdAt;
}
