package com.database.mapper;

import com.database.dto.user.CreateCustomerRequest;
import com.database.entity.Customer;
import com.database.dto.CustomerReportDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class CustomerMapper {
    public abstract Customer mapToCreateCustomer(CreateCustomerRequest customer);
    public abstract CustomerReportDTO toReportDTO(Customer customer);
}
