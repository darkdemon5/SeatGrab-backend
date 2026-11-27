package com.daas.seatgrabbackend.dto.userDto;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSignupReponseDto {

  private String id;
  private String name;
  private String email;
  private String dob;
  private String role;
  private String city;
  private List<String> bookingsId;
  private List<String> paymentsId;
  private List<String> ticketsId;
  private boolean isEmailVerified;
  private LocalDateTime createdAt;

}
