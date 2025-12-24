package com.courier.me.dto;

import com.courier.me.enums.ShipmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentDto {

    private String shipmentId;
    private String userId;
    private ShipmentStatus status;
}