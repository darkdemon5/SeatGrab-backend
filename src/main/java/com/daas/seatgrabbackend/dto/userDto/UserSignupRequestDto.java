package com.daas.seatgrabbackend.dto.userDto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSignupRequestDto {

  private String name;
  private String email;
  private String password;
  private String dob;
  private String city;
}
