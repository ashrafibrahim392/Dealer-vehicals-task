package com.task.dealer.vechical.dto.response;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class ApiErrorResponse {

    private String code;


    private Map<String, String> message = new HashMap<>();

    private LocalDateTime timestamp;
}
