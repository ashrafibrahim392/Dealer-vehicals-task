package com.task.dealer.vechical.service;

import com.task.dealer.vechical.dto.request.DealerRequest;
import com.task.dealer.vechical.dto.response.DealerResponse;
import com.task.dealer.vechical.dto.response.PageResponse;
import com.task.dealer.vechical.entity.Dealer;

import java.util.Map;
import java.util.UUID;

public interface DealerService {

    DealerResponse createDealer(UUID id, String tenantId, DealerRequest request);
    DealerResponse getDealerDetails(UUID id, String tenantId);

    Dealer getDealerById(UUID id);

    PageResponse<DealerResponse> getAllDealers(String tenantId, int size, int page, String sortBy, String direction);
    DealerResponse updateDealer(UUID id, String tenantId, DealerRequest request);

    Map<String, Long> countDealersBySubscription(String tenantId);
}
