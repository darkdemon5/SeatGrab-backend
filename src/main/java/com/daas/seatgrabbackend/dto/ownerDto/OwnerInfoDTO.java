package com.daas.seatgrabbackend.dto.ownerDto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OwnerInfoDTO {

  private String name;
  private String email;
  private String dob;
  private String theaterId;
  private LocalDateTime createdAt;
}
