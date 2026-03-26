package com.task.dealer.vechical.service.impl;

import com.task.dealer.vechical.dto.request.VehicleRequest;
import com.task.dealer.vechical.dto.response.PageResponse;
import com.task.dealer.vechical.dto.response.VehicleResponse;
import com.task.dealer.vechical.entity.Dealer;
import com.task.dealer.vechical.entity.Vehicle;
import com.task.dealer.vechical.entity.VehicleStatus;
import com.task.dealer.vechical.exception.ValidationException;
import com.task.dealer.vechical.mapper.VehicleMapper;
import com.task.dealer.vechical.repository.VehicleRepository;
import com.task.dealer.vechical.service.DealerService;
import com.task.dealer.vechical.service.VehicleService;
import com.task.dealer.vechical.specification.VehicleSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private  final DealerService dealerService;
    @Override
    public VehicleResponse createVehicle(UUID id, String tenantId, VehicleRequest request) {
        validateTenantId(tenantId);
        Dealer dealer = dealerService.getDealerById(request.getDealerId());
        Vehicle vehicle = vehicleMapper.toVehicle(request, tenantId,dealer);
        return vehicleMapper.toVehicleResponse(vehicleRepository.save(vehicle));
    }

    @Override
    public VehicleResponse getVehicleById(UUID id, String tenantId) {
        Vehicle vehicle = getVehicle(id, tenantId);
        return vehicleMapper.toVehicleResponse(vehicle);
    }

    @Override
    public PageResponse<VehicleResponse> getAllVehicles(
            String tenantId,
            int size,
            int page,
            String sortBy,
            String direction,
            String model,
            String status,
            Double priceMin,
            Double priceMax,String subscription) {
        validateTenantId(tenantId);
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

         Specification<Vehicle> spec = Specification.allOf(
                VehicleSpecifications.tenantEquals(tenantId),
                VehicleSpecifications.modelContains(model),
                VehicleSpecifications.statusEquals(status),
                VehicleSpecifications.priceGreaterThanOrEqual(priceMin),
                VehicleSpecifications.priceLessThanOrEqual(priceMax),
                 VehicleSpecifications.dealerSubscriptionEquals(subscription)
        );

        Page<Vehicle> vehiclePage = vehicleRepository.findAll(spec, pageable);

        return vehicleMapper.toPageResponse(vehiclePage);
    }


    @Override
    public VehicleResponse updateVehicle(UUID id, String tenantId, VehicleRequest request) {
        validateTenantId(tenantId);
        Vehicle vehicle = getVehicle(id, tenantId);
        if (request.getModel() != null) vehicle.setModel(request.getModel());
        if (request.getPrice() != 0) vehicle.setPrice(request.getPrice());
        if (request.getDealerId() != null) vehicle.getDealer().setId(request.getDealerId());
        if (request.getStatus() != null) vehicle.setStatus(VehicleStatus.valueOf(request.getStatus()));

        Vehicle updated = vehicleRepository.save(vehicle);
        return vehicleMapper.toVehicleResponse(updated);
    }


    @Override
    public void deleteVehicle(UUID id, String tenantId) {

    }

    private  void validateTenantId(String tenantId) {
        Optional.ofNullable(tenantId).orElseThrow(()-> new ValidationException("tenant must be provided"));
    }

    private Vehicle getVehicle(UUID id, String tenantId) {
        return vehicleRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ValidationException("Vehicle not found"));
    }

}
