package com.courier.me.dto;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class UserDTO {
    private String id;

    private String name;
    @Email
    private String email;
    private String phone;

    private List<Address> addresses = new ArrayList<>();

    private Instant createdAt = Instant.now();
}
