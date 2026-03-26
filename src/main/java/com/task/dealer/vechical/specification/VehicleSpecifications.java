

package com.task.dealer.vechical.specification;

import com.task.dealer.vechical.entity.SubscriptionType;
import com.task.dealer.vechical.entity.Vehicle;
import com.task.dealer.vechical.entity.VehicleStatus;
import org.springframework.data.jpa.domain.Specification;

public class VehicleSpecifications {

    public static Specification<Vehicle> tenantEquals(String tenantId) {
        return (root, query, cb) -> cb.equal(root.get("tenantId"), tenantId);
    }


    public static Specification<Vehicle> dealerSubscriptionEquals(String subscription) {
        return (root, query, cb) -> {
            if (subscription == null) return null;
            return cb.equal(root.join("dealer").get("subscriptionType"), SubscriptionType.valueOf(subscription));
        };
    }
    public static Specification<Vehicle> modelContains(String model) {
        return (root, query, cb) -> model == null ? null : cb.like(cb.lower(root.get("model")), "%" + model.toLowerCase() + "%");
    }

    public static Specification<Vehicle> statusEquals(String status) {
        return (root, query, cb) -> status == null ? null : cb.equal(root.get("status"), VehicleStatus.valueOf(status));
    }

    public static Specification<Vehicle> priceGreaterThanOrEqual(Double priceMin) {
        return (root, query, cb) -> priceMin == null ? null : cb.greaterThanOrEqualTo(root.get("price"), priceMin);
    }

    public static Specification<Vehicle> priceLessThanOrEqual(Double priceMax) {
        return (root, query, cb) -> priceMax == null ? null : cb.lessThanOrEqualTo(root.get("price"), priceMax);
    }
}

