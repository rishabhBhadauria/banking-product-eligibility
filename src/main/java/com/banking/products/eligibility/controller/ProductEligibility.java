package com.banking.products.eligibility.controller;

import com.banking.products.eligibility.Service.Eligibility;
import com.banking.products.eligibility.dto.request.EligibilityRequestDTO;
import com.banking.products.eligibility.dto.response.EligibilityResponseDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductEligibility {

    @Autowired
    Eligibility eligibilityService;


    @GetMapping("/{productType}/{productSubType}")
    public EligibilityResponseDTO fetchProductEligibility(
            @PathVariable @NotNull(message = "Product type is Mandatory.") String productType,
            @PathVariable @NotNull(message = "Subtype cannot be blank.") String productSubType){
        return eligibilityService.getProductEligibility(productType,productSubType);
    }
}
