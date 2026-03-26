package com.task.dealer.vechical.dto.response;

import com.task.dealer.vechical.entity.VehicleStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class VehicleResponse {

    private UUID id;
    private DealerResponse dealerResponse;
    private String model;
    private double price;
    private VehicleStatus status;
}
