package com.courier.me.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Address {
    private String type; // PICKUP / DELIVERY
    private String addressLine;
    private String city;
    private String pincode;
}
