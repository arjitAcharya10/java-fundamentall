package com.database.repository;

import com.database.entity.EmailSetting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmailSettingsRepository extends JpaRepository<EmailSetting, Integer> {
    Optional<EmailSetting> findByConfigKey(String configKey);
}
