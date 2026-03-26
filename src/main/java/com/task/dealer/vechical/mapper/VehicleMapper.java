package com.task.dealer.vechical.mapper;


import com.task.dealer.vechical.dto.request.VehicleRequest;
import com.task.dealer.vechical.dto.response.DealerResponse;
import com.task.dealer.vechical.dto.response.PageResponse;
import com.task.dealer.vechical.dto.response.VehicleResponse;
import com.task.dealer.vechical.entity.Dealer;
import com.task.dealer.vechical.entity.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring",uses = {DealerMapper.class})
public interface VehicleMapper {

    @Mapping(target = "tenantId", source = "tenantId")
    @Mapping(target = "id" ,ignore = true)
    Vehicle toVehicle(VehicleRequest request, String tenantId , Dealer dealer);

    @Mapping(target = "dealerResponse", source = "dealer")
    VehicleResponse toVehicleResponse(Vehicle vehicle);

    PageResponse<VehicleResponse> toPageResponse(Page<Vehicle> page);
}

