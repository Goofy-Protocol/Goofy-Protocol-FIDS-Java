package com.masl.goofy_protocol_fids.rest;

import com.masl.goofy_protocol_commons.dto.common.request.RegistrationRequestDto;
import com.masl.goofy_protocol_commons.dto.common.response.RegisterStatusDto;
import com.masl.goofy_protocol_commons.exception.common.client.HandleAlreadyRegistered;
import com.masl.goofy_protocol_commons.exception.common.client.InvalidRegisterCode;
import com.masl.goofy_protocol_commons.exception.common.client.RegistrationCodeAlreadyUsed;
import com.masl.goofy_protocol_commons.exception.common.client.RegistrationNotAllowed;
import com.masl.goofy_protocol_fids.auth.GoofyAuthUser;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocEndpoint;
import com.masl.goofy_protocol_fids.properties.RegisterProperties;
import com.masl.goofy_protocol_fids.service.RegistrationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fids-api/register")
@Tag(name = "Registration", description = "Endpoints relating to the Registration of Users")
public class RegistrationEndpoint {
    private final RegisterProperties registerProperties;
    private final RegistrationService registrationService;

    public RegistrationEndpoint(RegisterProperties registerProperties, RegistrationService registrationService) {
        this.registerProperties = registerProperties;
        this.registrationService = registrationService;
    }

    // TODO: Rate Limit
    @PostMapping
    @PreAuthorize("hasRole('ROLE_OUTSIDE_ENTITY')")
    @DocEndpoint(summary = "Attempt Registration", description = "To register, a registration code is required. The request needs to be signed with the keypair that wants to register.")
    public String register(@Valid @RequestBody String code, @AuthenticationPrincipal GoofyAuthUser auth) throws RegistrationNotAllowed, InvalidRegisterCode, HandleAlreadyRegistered, RegistrationCodeAlreadyUsed {
        if (!registerProperties.getRegistrationsAllowed())
            throw new RegistrationNotAllowed();

        registrationService.attemptRegistration(code, auth);
        return "Successfully registered user with handle: " + auth.getHandle();
    }

    @GetMapping("/status")
    @DocEndpoint(summary = "Get the Registration Status (Are Registrations allowed? How do they get checked?)")
    public RegisterStatusDto registrationsAllowed() {
        return new RegisterStatusDto(
                registerProperties.getRegistrationsAllowed(),
                registerProperties.getCheckMethod()
        );
    }

    @GetMapping("/valid")
    @DocEndpoint(summary = "Check if a Registration Code is Valid without using it")
    public boolean isRegistrationCodeValid(@RequestParam String code) {
        if (!registerProperties.getRegistrationsAllowed())
            return false;

        return registrationService.isCodeValid(code);
    }

    // TODO: Rate Limit
    @PostMapping("/request")
    @PreAuthorize("hasRole('ROLE_OUTSIDE_ENTITY')")
    @DocEndpoint(summary = "Request a Registration Code.", description = "You will either be manually contacted by a person or an automated system might send you an email/etc.")
    public void requestRegistrationCode(@Valid @RequestBody RegistrationRequestDto requestDto, @AuthenticationPrincipal GoofyAuthUser auth) throws RegistrationNotAllowed {
        if (!registerProperties.getRegistrationsAllowed())
            throw new RegistrationNotAllowed();
        registrationService.submitRegistrationRequest(requestDto, auth.getHandle());
    }
}
