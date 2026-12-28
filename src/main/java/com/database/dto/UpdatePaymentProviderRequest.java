package com.database.dto;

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
