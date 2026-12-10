package com.banking.products.eligibility.controller;

import com.banking.products.eligibility.Service.Eligibility;
import com.banking.products.eligibility.dto.request.EligibilityRequestDTO;
import com.banking.products.eligibility.dto.response.EligibilityResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductEligibility {

    @Autowired
    Eligibility eligibilityService;
    @GetMapping("/{productType}")
    public EligibilityResponseDTO fetchProductEligibility(@PathVariable String productType){
        return eligibilityService.getProductEligibility(productType);
    }
}
