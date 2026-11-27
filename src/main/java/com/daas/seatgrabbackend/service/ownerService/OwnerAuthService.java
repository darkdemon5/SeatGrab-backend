package com.daas.seatgrabbackend.service.ownerService;

import com.daas.seatgrabbackend.dto.ownerDto.*;
import com.daas.seatgrabbackend.models.Owner;
import com.daas.seatgrabbackend.repo.ownerRepo.OwnerRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
public class OwnerAuthService {

  private final OwnerRepo ownerRepo;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final SecurityContextRepository securityContextRepository;

  public OwnerAuthService(
      OwnerRepo ownerRepo,
      PasswordEncoder passwordEncoder,
      AuthenticationManager authenticationManager,
      SecurityContextRepository securityContextRepository) {
    this.ownerRepo = ownerRepo;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.securityContextRepository = securityContextRepository;
  }

  public ResponseEntity<OwnerInfoDTO> getOwner(String ownerId) {
    // Implementing the logic to get the owner details
    Owner owner = ownerRepo.getOwnerById(ownerId);
    if (owner == null) {
      return ResponseEntity.notFound().build();
    }

    OwnerInfoDTO ownerInfoDTO;
    try {
      ownerInfoDTO =
          new OwnerInfoDTO(
              owner.getName(),
              owner.getEmail(),
              owner.getDob(),
              owner.getTheaterId(),
              owner.getCreatedAt());
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    return ResponseEntity.ok(ownerInfoDTO);
  }

  public ResponseEntity<?> signupOwner(@NonNull OwnerSignupRequestDto ownerSignupRequestDto) {

    // Implementing sign up for owner
    String email = ownerSignupRequestDto.getEmail().trim().toLowerCase(Locale.ROOT);
    if (ownerRepo.existsByEmail(email)) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Email exists!!!"));
    }
    OwnerSignupResponseDto responseDto;
    try {

      Owner owner = new Owner();
      owner.setId(UUID.randomUUID().toString());
      owner.setName(ownerSignupRequestDto.getName());
      owner.setEmail(email);
      owner.setPassword(passwordEncoder.encode(ownerSignupRequestDto.getPassword()));
      owner.setDob(ownerSignupRequestDto.getDob());
      owner.setEmailVerified(false);
      owner.setBusinessName(ownerSignupRequestDto.getBusinessName());
      owner.setCreatedAt(LocalDateTime.now());
      owner.setRole("ROLE_OWNER");
      Owner savedOwner = ownerRepo.save(owner);

      responseDto =
          new OwnerSignupResponseDto(
              savedOwner.getId(),
              savedOwner.getName(),
              savedOwner.getEmail(),
              savedOwner.getDob(),
              savedOwner.getRole(),
              savedOwner.isEmailVerified(),
              savedOwner.getCreatedAt());
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(Map.of("message", "Owner Signed Up!!!", "owner data", responseDto));
  }

  public ResponseEntity<?> signinOwner(
      @NonNull OwnerSigninRequest ownerSigninRequest,
      HttpServletRequest httptRequest,
      HttpServletResponse httpResponse) {
    // Implementing sign in for owner
    //        Owner owner = ownerRepo.getOwnerByEmail(email);
    //        if(!ownerRepo.existsByEmail(email)){
    //            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Invalid
    // credentials!!!"));
    //        }
    //        else{
    //
    //            if (!passwordEncoder.matches(ownerSigninRequest.getPassword(),
    // owner.getPassword())){
    //                return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message",
    // "Invalid credentials!!!"));
    //            }
    //        }

    Authentication authentication =
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken.unauthenticated(
                ownerSigninRequest.getEmail(), ownerSigninRequest.getPassword()));

    SecurityContext context = SecurityContextHolder.createEmptyContext();

    context.setAuthentication(authentication);

    SecurityContextHolder.setContext(context);

    securityContextRepository.saveContext(context, httptRequest, httpResponse);

    System.out.println(context);

    String email = ownerSigninRequest.getEmail().trim().toLowerCase(Locale.ROOT);
    Owner owner = ownerRepo.getOwnerByEmail(email);
    OwnerSigninResponse ownerSigninResponse =
        new OwnerSigninResponse(
            owner.getId(),
            owner.getName(),
            owner.getEmail(),
            owner.getDob(),
            owner.isEmailVerified(),
            owner.getCreatedAt());
    return ResponseEntity.status(HttpStatus.ACCEPTED)
        .body(Map.of("message", "You are signed in", "Ownerdata", ownerSigninResponse));
  }
}
