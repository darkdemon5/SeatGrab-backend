package com.daas.seatgrabbackend.service.userService;

import com.daas.seatgrabbackend.dto.userDto.*;
import com.daas.seatgrabbackend.extraComponents.MailNormalization;
import com.daas.seatgrabbackend.models.User;
import com.daas.seatgrabbackend.repo.userRepo.UserRepo;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import com.daas.seatgrabbackend.extraComponents.GetSetData;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
public class UserAuthService {

  private final UserRepo userRepo;
  private final AuthenticationManager authenticationManager;
  private final SecurityContextRepository securityContextRepository;
  private final GetSetData getSetData;
  private final MailNormalization mailNormalization;

  public UserAuthService(
          UserRepo userRepo,
          AuthenticationManager authenticationManager,
          SecurityContextRepository securityContextRepository,
          GetSetData getSetData,
          MailNormalization mailNormalization) {
    this.userRepo = userRepo;
    this.authenticationManager = authenticationManager;
    this.securityContextRepository = securityContextRepository;
    this.getSetData = getSetData;
    this.mailNormalization = mailNormalization;
  }

  public ResponseEntity<?> getUser(String userId) {
    if (!userRepo.existsUserById(userId)) {
      return ResponseEntity.status(HttpStatus.ACCEPTED).body(Map.of("Message", "User not found"));
    }

    Optional<User> user = userRepo.findUserById(userId);
    User foundUser = user.orElseThrow();
    GetUserResponseDto getUserResponseDto = new GetUserResponseDto();
    getUserResponseDto = getSetData.GetUserResponseGetterSetter(foundUser, getUserResponseDto);

    return ResponseEntity.status(HttpStatus.ACCEPTED)
        .body(Map.of("Message", "User found", "User data", getUserResponseDto));
  }


  public ResponseEntity<?> signUpUser(UserSignupRequestDto userSignupRequestDto) {
    String email = userSignupRequestDto.getEmail();
    if (!mailNormalization.UserEmailDuplicateCheck(email)) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("Message", "Invalid Credentials"));
    }

    User user = new User();
    user = getSetData.UserSignupGetterSetter(user, userSignupRequestDto);
    User savedUser = userRepo.save(user);
    UserSignupReponseDto userSignupReponseDto = new UserSignupReponseDto();
    userSignupReponseDto = getSetData.UserSignupResponseGetterSetter(savedUser, userSignupReponseDto);

    return ResponseEntity.status(HttpStatus.CREATED)
        .body(Map.of("message", "Signed Up!!!", "user data", userSignupReponseDto));
  }


  public ResponseEntity<?> signInUser(UserSigninRequestDto userSigninRequestDto, HttpServletRequest httpRequest,
                                      HttpServletResponse httpResponse) {

    String email = userSigninRequestDto.getEmail().trim().toLowerCase(Locale.ROOT);

    Authentication authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken.unauthenticated(email, userSigninRequestDto.getPassword()));
    SecurityContext context = SecurityContextHolder.createEmptyContext();
    context.setAuthentication(authentication);
    SecurityContextHolder.setContext(context);
    securityContextRepository.saveContext(context, httpRequest, httpResponse);
    Optional<User> user = userRepo.findUserByEmail(email);
    User foundUser = user.orElseThrow();
    UserSigninResponseDto userSigninResponseDto = new UserSigninResponseDto();
    userSigninResponseDto = getSetData.UserSigninResponseGetterSetter(foundUser, userSigninResponseDto);

    return ResponseEntity.status(HttpStatus.ACCEPTED)
        .body(Map.of("message", "Signed In!!!", "user data", userSigninResponseDto));
  }
}
