package com.task.dealer.vechical.service;
import com.task.dealer.vechical.dto.request.VehicleRequest;

import com.task.dealer.vechical.dto.response.VehicleResponse;
import com.task.dealer.vechical.dto.response.PageResponse;

import java.util.UUID;

public interface VehicleService {

    VehicleResponse createVehicle(UUID id, String tenantId, VehicleRequest request);
    VehicleResponse getVehicleById(UUID id, String tenantId);

    PageResponse<VehicleResponse> getAllVehicles(
            String tenantId,
            int size,
            int page,
            String sortBy,
            String direction,
            String model,
            String status,
            Double priceMin,
            Double priceMax,String subscription);

    VehicleResponse updateVehicle(UUID id, String tenantId, VehicleRequest request);
    void deleteVehicle(UUID id, String tenantId);
}
