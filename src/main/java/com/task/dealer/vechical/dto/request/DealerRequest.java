package com.task.dealer.vechical.dto.request;
import com.task.dealer.vechical.entity.SubscriptionType;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class DealerRequest {
    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotNull
    private SubscriptionType subscriptionType;

    // Getters & Setters
}
