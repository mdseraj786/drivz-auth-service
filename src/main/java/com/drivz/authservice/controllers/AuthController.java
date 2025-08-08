package com.drivz.authservice.controllers;


import com.drivz.authservice.dtos.PassengerDto;
import com.drivz.authservice.dtos.PassengerSingUpRequestDto;
import com.drivz.authservice.services.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/singup/passenger")
    public ResponseEntity<PassengerDto> signUp(@RequestBody PassengerSingUpRequestDto passengerSingupRequestDto){
        PassengerDto savedResponse = authService.signupPassenger(passengerSingupRequestDto);
        return new ResponseEntity<>(savedResponse, HttpStatus.CREATED);
    }
}
