package com.task.dealer.vechical.dto.response;

import com.task.dealer.vechical.entity.SubscriptionType;
import lombok.*;

import java.util.UUID;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DealerResponse {

    private UUID id;
    private String name;
    private String email;
    private SubscriptionType subscriptionType;



}

