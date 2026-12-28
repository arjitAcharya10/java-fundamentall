package com.database.dto.payment;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdatePaymentProviderRequest {
    private String uniqueId;
    private String providerCode;
    private String providerName;
    private Boolean enabled;
    private Boolean isDefault;
    private Integer priority;
}
