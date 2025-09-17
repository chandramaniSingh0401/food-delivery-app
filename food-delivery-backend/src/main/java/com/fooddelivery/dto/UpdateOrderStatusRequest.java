package com.fooddelivery.dto;

import lombok.Data;
import org.springframework.stereotype.Component;
import jakarta.validation.constraints.NotBlank;

@Data
@Component
public class UpdateOrderStatusRequest {

    @NotBlank
    private String status;

}
