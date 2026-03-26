package com.task.dealer.vechical.repository;

import com.task.dealer.vechical.entity.Dealer;
import com.task.dealer.vechical.entity.SubscriptionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DealerRepository extends JpaRepository<Dealer, UUID> {

    Optional<Dealer> findByEmail(String email);

    Optional<Dealer> findByIdNotAndEmail(UUID id , String email);

    Optional<Dealer> findByIdAndTenantId(UUID id , String tenantId);

    Page<Dealer> findAllByTenantId(String tenantId, Pageable pageable);

    long countByTenantIdAndSubscriptionType(String tenantId, SubscriptionType subscriptionType);
    long countBySubscriptionType(SubscriptionType subscriptionType);

}
