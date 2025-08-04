package com.drivz.authservice.dtos;


import lombok.*;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PassengerDto {

    private long id;
    private String name;
    private String email;
    private String password; // hashed password
    private String phoneNumber;
    private Date createdAt;
}

