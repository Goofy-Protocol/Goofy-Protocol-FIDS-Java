package com.masl.goofy_protocol_fids.test_data.dev_prod;

import com.masl.goofy_protocol_fids.entity.RegistrationCode;
import com.masl.goofy_protocol_fids.service.RegistrationService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Order(5)
@Profile({"dev", "prod"})
public class TestDataRegistration implements CommandLineRunner {
    private final RegistrationService registrationService;

    public TestDataRegistration(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @Transactional
    @Override
    public void run(String @NonNull ... args) {
        log.info("> Checking for existing registration codes...");
        if (registrationService.anyUsedCodesExist())  {
            log.info("> Registration codes already exist and have been used.");
            return;
        }

        if (registrationService.anyCodesExist()) {
            log.info("> Registration codes already exist, but have not been used!");
            RegistrationCode code = registrationService.getAllUnusedCodes().getFirst();
            log.warn("> Existing unused registration code: {}", code.getCode());
            return;
        }

        // Create Starter Admin Code
        RegistrationCode code = registrationService.createNewRegistrationCode(true);
        log.warn("> Created initial admin registration code: {}", code.getCode());
    }
}
