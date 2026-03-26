package com.task.dealer.vechical.contoller;

import com.task.dealer.vechical.dto.request.DealerRequest;
import com.task.dealer.vechical.dto.response.DealerResponse;
import com.task.dealer.vechical.dto.response.PageResponse;
import com.task.dealer.vechical.service.DealerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/dealers")
public class DealerController {

    private final DealerService dealerService;

    public DealerController(DealerService dealerService) {
        this.dealerService = dealerService;
    }

    @PostMapping
    public ResponseEntity<DealerResponse> createDealer(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody DealerRequest request) {

        DealerResponse dealer = dealerService.createDealer(UUID.randomUUID(), tenantId, request);
        return ResponseEntity.ok(dealer);
    }


    @GetMapping("/{id}")
    public ResponseEntity<DealerResponse> getDealerById(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable UUID id) {

        DealerResponse dealer = dealerService.getDealerDetails(id, tenantId);
        return ResponseEntity.ok(dealer);
    }

    @GetMapping
    public ResponseEntity<PageResponse<DealerResponse>> getAllDealers(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam int size ,@RequestParam int page,@RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction ) {

        PageResponse<DealerResponse> dealers = dealerService.getAllDealers(tenantId, size,page,sortBy, direction);
        return ResponseEntity.ok(dealers);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<DealerResponse> updateDealer(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable UUID id,
            @Valid @RequestBody DealerRequest  request) {


        DealerResponse dealer = dealerService.updateDealer(id, tenantId, request);
        return ResponseEntity.ok(dealer);
    }

    @GetMapping("/admin/countBySubscription")
    @PreAuthorize("hasRole('GLOBAL_ADMIN')")
    public ResponseEntity<Map<String, Long>> countBySubscription(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        Map<String, Long> counts = dealerService.countDealersBySubscription(tenantId);
        return ResponseEntity.ok(counts);
    }

}

