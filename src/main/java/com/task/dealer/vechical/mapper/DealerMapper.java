package com.task.dealer.vechical.mapper;

import com.task.dealer.vechical.dto.request.DealerRequest;
import com.task.dealer.vechical.dto.response.DealerResponse;
import com.task.dealer.vechical.entity.Dealer;
import com.task.dealer.vechical.dto.response.PageResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface DealerMapper {

    Dealer toDealer (DealerRequest dealerRequest , String tenantId );

    DealerResponse toDealerResponse(Dealer dealer);

    PageResponse<DealerResponse> toPageResponse(Page<Dealer> page);
}
