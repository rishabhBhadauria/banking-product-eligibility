package com.banking.products.eligibility.Service.Impl;

import com.banking.products.eligibility.Service.Eligibility;
import com.banking.products.eligibility.dto.request.EligibilityRequestDTO;
import com.banking.products.eligibility.dto.response.EligibilityResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class EligibilityImpl implements Eligibility {
    @Override
    public EligibilityResponseDTO getProductEligibility(String productType) {
        System.out.println("Product : "+ productType);
         EligibilityResponseDTO res = new EligibilityResponseDTO();
         res.setIsEligible(true);
         return res;
    }


}
