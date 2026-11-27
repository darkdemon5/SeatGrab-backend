package com.daas.seatgrabbackend.extraComponents;

import com.daas.seatgrabbackend.dto.userDto.GetUserResponseDto;
import com.daas.seatgrabbackend.dto.userDto.UserSigninResponseDto;
import com.daas.seatgrabbackend.dto.userDto.UserSignupReponseDto;
import com.daas.seatgrabbackend.dto.userDto.UserSignupRequestDto;
import com.daas.seatgrabbackend.models.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class GetSetData {
    private final PasswordEncoder passwordEncoder;

    public GetSetData(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public User UserSignupGetterSetter(User user, UserSignupRequestDto userSignupRequestDto){
        user.setId(UUID.randomUUID().toString());
        user.setName(userSignupRequestDto.getName());
        user.setEmail(userSignupRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(userSignupRequestDto.getPassword()));
        user.setDob(userSignupRequestDto.getDob());
        user.setCity(userSignupRequestDto.getCity());
        user.setCreatedAt(LocalDateTime.now());
        user.setRole("ROLE_USER");
        return user;
    }

    public UserSignupReponseDto UserSignupResponseGetterSetter(User savedUser, UserSignupReponseDto userSignupReponseDto){
        userSignupReponseDto.setId(savedUser.getId());
        userSignupReponseDto.setName(savedUser.getName());
        userSignupReponseDto.setEmail(savedUser.getEmail());
        userSignupReponseDto.setDob(savedUser.getDob());
        userSignupReponseDto.setCity(savedUser.getCity());
        userSignupReponseDto.setBookingsId(savedUser.getBookingsId());
        userSignupReponseDto.setPaymentsId(savedUser.getPaymentsId());
        userSignupReponseDto.setTicketsId(savedUser.getTicketsId());
        userSignupReponseDto.setEmailVerified(savedUser.isEmailVerified());
        userSignupReponseDto.setCreatedAt(LocalDateTime.now());
        userSignupReponseDto.setRole("ROLE_USER");
        return userSignupReponseDto;
    }

    public UserSigninResponseDto UserSigninResponseGetterSetter(User foundUser, UserSigninResponseDto userSigninResponseDto){

        userSigninResponseDto.setId(foundUser.getId());
        userSigninResponseDto.setName(foundUser.getName());
        userSigninResponseDto.setEmail(foundUser.getEmail());
        userSigninResponseDto.setDob(foundUser.getDob());
        userSigninResponseDto.setCity(foundUser.getCity());
        userSigninResponseDto.setBookingsId(foundUser.getBookingsId());
        userSigninResponseDto.setPaymentsId(foundUser.getPaymentsId());
        userSigninResponseDto.setTicketsId(foundUser.getTicketsId());
        userSigninResponseDto.setEmailVerified(foundUser.isEmailVerified());
        userSigninResponseDto.setCreatedAt(LocalDateTime.now());
        userSigninResponseDto.setRole("ROLE_USER");
        return userSigninResponseDto;
    }

    public GetUserResponseDto GetUserResponseGetterSetter(User foundUser, GetUserResponseDto getUserResponseDto){
        getUserResponseDto.setId(foundUser.getId());
        getUserResponseDto.setName(foundUser.getName());
        getUserResponseDto.setEmail(foundUser.getEmail());
        getUserResponseDto.setDob(foundUser.getDob());
        getUserResponseDto.setCity(foundUser.getCity());
        getUserResponseDto.setBookingsId(foundUser.getBookingsId());
        getUserResponseDto.setPaymentsId(foundUser.getPaymentsId());
        getUserResponseDto.setTicketsId(foundUser.getTicketsId());
        getUserResponseDto.setEmailVerified(foundUser.isEmailVerified());
        getUserResponseDto.setCreatedAt(LocalDateTime.now());
        getUserResponseDto.setRole("ROLE_USER");
        return getUserResponseDto;
    }

}
