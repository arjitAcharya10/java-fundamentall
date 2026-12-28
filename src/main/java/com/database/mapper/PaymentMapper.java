package com.database.mapper;

import com.database.dto.payment.PaymentReportDTO;
import com.database.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class PaymentMapper {

    @Mapping(source = "customer.name", target = "customerName")
    @Mapping(source = "customer.uniqueId", target = "customerUniqueId")
    public abstract PaymentReportDTO toPaymentReportDTO(Payment payment);
}
