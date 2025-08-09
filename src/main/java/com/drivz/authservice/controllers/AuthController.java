package com.drivz.authservice.controllers;


import com.drivz.authservice.dtos.AuthRequestDto;
import com.drivz.authservice.dtos.PassengerDto;
import com.drivz.authservice.dtos.PassengerSingUpRequestDto;
import com.drivz.authservice.services.AuthService;
import com.drivz.authservice.services.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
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
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/signup/passenger")
    public ResponseEntity<PassengerDto> signUp(@RequestBody PassengerSingUpRequestDto passengerSingupRequestDto) {
        System.out.println("this is signup ");
        PassengerDto savedResponse = authService.signupPassenger(passengerSingupRequestDto);
        return new ResponseEntity<>(savedResponse, HttpStatus.CREATED);
    }

    @PostMapping("/signin/passenger")
    public ResponseEntity<?> signIn(@RequestBody AuthRequestDto authRequestDto, HttpServletRequest request, HttpServletResponse response) {

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        authRequestDto.getEmail(),
                        authRequestDto.getPassword()));

        if (authentication.isAuthenticated()) {
            String jwtToken = jwtService.createToken(authRequestDto.getEmail());
            ResponseCookie cookie = ResponseCookie.from("jwtToken", jwtToken)
                    .httpOnly(true)
                    .secure(false)
                    .path("/")
                    .maxAge(cookiesExpiry)
                    .build();
            response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
            response.setHeader("custom", "123456");
            return new ResponseEntity<>(jwtToken, HttpStatus.OK);
        }

        return new ResponseEntity<>("Authentication not successful ", HttpStatus.OK);
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();
        for (Cookie c : cookies) {
            if ("jwtToken".equals(c.getName())) {
                System.out.println(c.getName() + " " + c.getValue());
            }
        }
       
        return ResponseEntity.ok("success");
    }
}
