package com.daas.seatgrabbackend.dto.ownerDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OwnerSignupRequestDto {

  private String name;
  private String email;
  private String password;
  private String dob;
}
