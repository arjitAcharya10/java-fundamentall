package com.database.repository;

import com.database.entity.PaymentProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentProviderRepository extends JpaRepository<PaymentProvider, Long> {
    Optional<PaymentProvider> findByProviderCodeAndEnabledTrue(String providerCode);
    Optional<PaymentProvider> findFirstByIsDefaultTrue();
    PaymentProvider findByUniqueId(String uniqueId);
}
