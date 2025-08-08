package com.drivz.authservice.controllers;


import com.drivz.authservice.dtos.AuthRequestDto;
import com.drivz.authservice.dtos.PassengerDto;
import com.drivz.authservice.dtos.PassengerSingUpRequestDto;
import com.drivz.authservice.services.AuthService;
import com.drivz.authservice.services.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Value("${cookies-expiry}")
    private int cookiesExpiry;

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/singup/passenger")
    public ResponseEntity<PassengerDto> signUp(@RequestBody PassengerSingUpRequestDto passengerSingupRequestDto) {
        PassengerDto savedResponse = authService.signupPassenger(passengerSingupRequestDto);
        return new ResponseEntity<>(savedResponse, HttpStatus.CREATED);
    }

    @PostMapping("/signin/passenger")
    public ResponseEntity<?> signIn(@RequestBody AuthRequestDto authRequestDto, HttpServletResponse response) {

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        authRequestDto.getEmail(),
                        authRequestDto.getPassword()));

        if (authentication.isAuthenticated()) {
            String jwtToken = jwtService.createToken(authRequestDto.getEmail());
            ResponseCookie cookie = ResponseCookie.from("jwtToken", jwtToken)
                    .httpOnly(true)
                    .maxAge(cookiesExpiry)
                    .build();
            response.setHeader(HttpHeaders.SET_COOKIE,cookie.toString());
            response.setHeader("custom", "123456");
            return new ResponseEntity<>(jwtToken, HttpStatus.OK);
        }
        System.out.println("outside");
        return new ResponseEntity<>("Authentication not successful ", HttpStatus.OK);
    }
}
