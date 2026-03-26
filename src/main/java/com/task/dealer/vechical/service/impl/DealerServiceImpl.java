package com.task.dealer.vechical.service.impl;

import com.task.dealer.vechical.dto.request.DealerRequest;
import com.task.dealer.vechical.dto.response.DealerResponse;
import com.task.dealer.vechical.entity.Dealer;
import com.task.dealer.vechical.entity.SubscriptionType;
import com.task.dealer.vechical.exception.ValidationException;
import com.task.dealer.vechical.mapper.DealerMapper;
import com.task.dealer.vechical.repository.DealerRepository;
import com.task.dealer.vechical.dto.response.PageResponse;
import com.task.dealer.vechical.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DealerServiceImpl implements DealerService {

    private final DealerMapper dealerMapper;
    private final DealerRepository dealerRepository;
    @Override
    public DealerResponse createDealer(UUID id, String tenantId, DealerRequest request) {
        validateRequest(request, tenantId);
        Dealer dealer = dealerRepository.save(dealerMapper.toDealer(request,tenantId));
         return dealerMapper.toDealerResponse(dealer);
    }
    @Override
    public DealerResponse getDealerDetails(UUID id, String tenantId) {
        validateTenantId(tenantId);
        Dealer dealer = dealerRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ValidationException("Dealer not found or cross-tenant access blocked"));
        return dealerMapper.toDealerResponse(dealer);
    }

    @Override
    public Dealer getDealerById(UUID id){
        return dealerRepository.findById(id).orElseThrow(()-> new ValidationException("Dealer not found"));
    }

    @Override
    public PageResponse<DealerResponse> getAllDealers(String tenantId, int size, int page,String sortBy, String direction) {
        validateTenantId(tenantId);
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Dealer> dealerPage = dealerRepository.findAllByTenantId(tenantId, pageable);
        return dealerMapper.toPageResponse(dealerPage);
    }

    @Override
    public DealerResponse updateDealer(UUID id, String tenantId, DealerRequest request) {
        validateUpdateRequest(id,request,tenantId);
        Dealer dealer = dealerRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ValidationException("Dealer not found or cross-tenant access blocked"));

        if (request.getName() != null) dealer.setName(request.getName());
        if (request.getEmail() != null) dealer.setEmail(request.getEmail());
        if (request.getSubscriptionType() != null) dealer.setSubscriptionType(request.getSubscriptionType());

        Dealer updated = dealerRepository.save(dealer);
        return dealerMapper.toDealerResponse(updated);
    }

    @Override
    public Map<String, Long> countDealersBySubscription(String tenantId) {
        if (tenantId != null && !tenantId.isBlank()) {
            // Per-tenant count
            long basicCount = dealerRepository.countByTenantIdAndSubscriptionType(tenantId, SubscriptionType.BASIC);
            long premiumCount = dealerRepository.countByTenantIdAndSubscriptionType(tenantId, SubscriptionType.PREMIUM);

            return Map.of(
                    "BASIC", basicCount,
                    "PREMIUM", premiumCount
            );
        } else {
            // Overall count across all tenants
            long basicCount = dealerRepository.countBySubscriptionType(SubscriptionType.BASIC);
            long premiumCount = dealerRepository.countBySubscriptionType(SubscriptionType.PREMIUM);

            return Map.of(
                    "BASIC", basicCount,
                    "PREMIUM", premiumCount
            );
        }
    }

    private void validateRequest(DealerRequest request,String tenantId) {
        validateTenantId(tenantId);
        Optional<Dealer> dealer  =  dealerRepository.findByEmail(request.getEmail());
        if(dealer.isPresent()){
            throw new ValidationException("Email Already used");
        }
    }
    private void validateUpdateRequest(UUID id ,DealerRequest request,String tenantId) {
        validateTenantId(tenantId);
        Optional<Dealer> dealer  =  dealerRepository.findByIdNotAndEmail(id,request.getEmail());
        if(dealer.isPresent()){
            throw new ValidationException("Email Already used");
        }
    }

    private static void validateTenantId(String tenantId) {
        Optional.ofNullable(tenantId).orElseThrow(()-> new ValidationException("tenant must be provided"));
    }
}
