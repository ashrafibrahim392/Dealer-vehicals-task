package com.task.dealer.vechical.contoller;

import com.task.dealer.vechical.dto.request.VehicleRequest;
import com.task.dealer.vechical.dto.response.PageResponse;
import com.task.dealer.vechical.dto.response.VehicleResponse;
import com.task.dealer.vechical.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;


    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody VehicleRequest request) {


        VehicleResponse vehicle = vehicleService.createVehicle(UUID.randomUUID(), tenantId, request);
        return ResponseEntity.ok(vehicle);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> getVehicleById(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable UUID id) {

        if (tenantId == null || tenantId.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        VehicleResponse vehicle = vehicleService.getVehicleById(id, tenantId);
        return ResponseEntity.ok(vehicle);
    }


    @GetMapping
    public ResponseEntity<PageResponse<VehicleResponse>> getAllVehicles(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam int size,
            @RequestParam int page,
            @RequestParam(defaultValue = "model") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Double priceMin,
            @RequestParam(required = false) Double priceMax,  @RequestParam(required = false) String subscription) {

        PageResponse<VehicleResponse> vehicles = vehicleService.getAllVehicles(
                tenantId, size, page, sortBy, direction, model, status, priceMin, priceMax,subscription);

        return ResponseEntity.ok(vehicles);
    }



    @PatchMapping("/{id}")
    public ResponseEntity<VehicleResponse> updateVehicle(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable UUID id,
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse vehicle = vehicleService.updateVehicle(id, tenantId, request);
        return ResponseEntity.ok(vehicle);
    }

//    // DELETE /vehicles/{id}
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteVehicle(
//            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
//            @PathVariable UUID id) {
//
//        if (tenantId == null || tenantId.isBlank()) {
//            return ResponseEntity.badRequest().build();
//        }
//
//        vehicleService.deleteVehicle(id, tenantId);
//        return ResponseEntity.noContent().build();
//    }
}

