package com.task.dealer.vechical.dto.request;

import com.task.dealer.vechical.entity.VehicleStatus;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
@Getter
@Setter
public class VehicleRequest {

    @NotNull
    private UUID dealerId;

    @NotBlank
    private String model;

    @Positive
    private double price;

    @NotNull
    private String status;


}
