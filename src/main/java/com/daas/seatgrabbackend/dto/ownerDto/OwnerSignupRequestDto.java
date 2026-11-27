package com.daas.seatgrabbackend.dto.ownerDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OwnerSignupRequestDto {

  private String name;
  private String email;
  private String password;
  private String dob;
  private String role;
  private String businessName;
  private LocalDateTime createdAt;
}
