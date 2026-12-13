package com.banking.products.eligibility.Service;

import com.banking.products.eligibility.dto.request.EligibilityRequestDTO;
import com.banking.products.eligibility.dto.response.EligibilityResponseDTO;

public interface Eligibility {
    public EligibilityResponseDTO getProductEligibility(String productType, String productSubType);
}
