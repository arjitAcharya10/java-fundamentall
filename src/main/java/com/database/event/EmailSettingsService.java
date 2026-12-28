package com.database.event;

import com.database.entity.EmailSetting;
import com.database.repository.EmailSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailSettingsService {

    private final EmailSettingsRepository emailSettingsRepository;

    public int getMaxRetries() {
        return getIntegerSetting("MAX_RETRIES");
    }

    public int getRetryDelaySeconds() {
        return getIntegerSetting("RETRY_DELAY_SECONDS");
    }

    private int getIntegerSetting(String key) {
        EmailSetting setting = emailSettingsRepository.findByConfigKey(key).orElseThrow(() ->
                new RuntimeException("Email configuration not found: " + key));
        return Integer.parseInt(setting.getConfigValue());
    }
}
