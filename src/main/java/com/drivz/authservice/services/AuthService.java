package com.drivz.authservice.services;

import com.drivz.authservice.dtos.PassengerDto;
import com.drivz.authservice.dtos.PassengerSingUpRequestDto;
import com.drivz.authservice.models.Passenger;
import com.drivz.authservice.repository.PassengerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final PassengerRepository  passengerRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    public AuthService(PassengerRepository passengerRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.passengerRepository = passengerRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }


    public PassengerDto signupPassenger(PassengerSingUpRequestDto passengerSingUpRequestDto){

        Passenger passenger = Passenger.builder()
                .email(passengerSingUpRequestDto.getEmail())
                .name(passengerSingUpRequestDto.getName())
                .password(bCryptPasswordEncoder.encode(passengerSingUpRequestDto.getPassword()))
                .phoneNumber(passengerSingUpRequestDto.getPhoneNumber())
                .build();

        Passenger savedPassenger = passengerRepository.save(passenger);
        
        return PassengerDto.fromPassenger(savedPassenger);
    }
}
