package com.drivz.authservice.services;

import com.drivz.authservice.helpers.AuthPassenger;
import com.drivz.authservice.models.Passenger;
import com.drivz.authservice.repository.PassengerRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;
/* this is responsible for loading user in the form of UserDetails object for Auth   */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PassengerRepository passengerRepository;

    public UserDetailsServiceImpl(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Passenger> passenger = passengerRepository.findByEmail(email);
        if(passenger.isPresent()){
            return new AuthPassenger(passenger.get());
        }
        return null;
    }
}
