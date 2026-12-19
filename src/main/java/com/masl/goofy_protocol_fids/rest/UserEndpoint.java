package com.masl.goofy_protocol_fids.rest;

import com.masl.goofy_protocol_commons.exception.common.server.PublicKeyLookupFailed;
import com.masl.goofy_protocol_core.crypto.connected.GenericHandleCrypto;
import com.masl.goofy_protocol_fids.auth.GoofyAuthUser;
import com.masl.goofy_protocol_fids.config.ROLES;
import com.masl.goofy_protocol_fids.crypto.FidsHandleCrypto;
import com.masl.goofy_protocol_commons.dto.fids.response.HandleLookupDto;
import com.masl.goofy_protocol_commons.dto.fids.response.MyUserInfoDto;
import com.masl.goofy_protocol_fids.entity.IdentityStorageEntry;
import com.masl.goofy_protocol_fids.entity.User;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocEndpoint;
import com.masl.goofy_protocol_fids.properties.GeneralProperties;
import com.masl.goofy_protocol_fids.repository.IdentityStorageEntryRepository;
import com.masl.goofy_protocol_fids.repository.UserRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

// TODO: Write tests
@Slf4j
@RestController
@RequestMapping("/fids-api/user")
@Tag(name = "User", description = "Endpoints relating to User Info")
public class UserEndpoint {
    private final UserRepository userRepository;
    private final IdentityStorageEntryRepository identityRepository;
    private final GeneralProperties generalProperties;
    private final FidsHandleCrypto handleCrypto;

    public UserEndpoint(UserRepository userRepository, IdentityStorageEntryRepository identityRepository, GeneralProperties generalProperties, FidsHandleCrypto handleCrypto) {
        this.userRepository = userRepository;
        this.identityRepository = identityRepository;
        this.generalProperties = generalProperties;
        this.handleCrypto = handleCrypto;
    }

    // Get My User Info (Handle, Public Key, Auth Role, ...)
    @GetMapping("/info")
    @PreAuthorize("hasRole('ROLE_REGISTERED_IDENTITY')")
    @DocEndpoint(summary = "Gets Information for the current User", description = "This Endpoint returns information about the current user/identity, including their handle, public key, and authentication role.")
    public MyUserInfoDto myInfo(@AuthenticationPrincipal GoofyAuthUser auth) {
        if (auth.getUser()) {
            User user = userRepository.findByHandle(auth.getHandle());
            return new MyUserInfoDto(auth.getHandle(), generalProperties.getDomain(), user.getPubSplitKey(), user.isAdmin() ? ROLES.AuthRoleEnumDto.ADMIN : ROLES.AuthRoleEnumDto.REGISTERED_USER, user.isRestricted());
        } else if (auth.getIdentity()) {
            IdentityStorageEntry entry = identityRepository.findByHandle(auth.getHandle());
            return new MyUserInfoDto(auth.getHandle(), generalProperties.getDomain(), entry.getPubSplitKey(), ROLES.AuthRoleEnumDto.REGISTERED_IDENTITY, false);
        }
        return new MyUserInfoDto(auth.getHandle(), "", "", ROLES.AuthRoleEnumDto.OUTSIDE_ENTITY, false);
    }

    // Look Up User / Public Key Info based on Handle (Check if moved)
    @GetMapping("/lookup/{handle}")
    @DocEndpoint(summary = "Looks up a User or Identity by Handle", description = "This Endpoint allows you to look up a user or identity by their handle")
    public HandleLookupDto lookupUser(@PathVariable String handle) throws PublicKeyLookupFailed {
        String strippedHandle = GenericHandleCrypto.stripPotentialDomainFromHandle(handle);

        // TODO: Handle Moving User
        // Check if its a user
        User user = userRepository.findByHandle(strippedHandle);
        if (user != null)
            return new HandleLookupDto(strippedHandle, generalProperties.getDomain(), user.getPubSplitKey(), true);

        // TODO: Handle Moving Identity
        // Check if its a registered identity
        IdentityStorageEntry entry = identityRepository.findByHandle(strippedHandle);
        if (entry != null)
            return new HandleLookupDto(strippedHandle, generalProperties.getDomain(), entry.getPubSplitKey(), true);

        // Try getting public key from cache/external lookup
        String localLookup = handleCrypto.getPublicSplitKeyFromHandle(handle);
        if (localLookup != null) {
            String optDomain = GenericHandleCrypto.getPotentialDomainFromHandle(handle);
            // TODO: Maybe redirect or treat a bit differently, especially if we add extra info then we need some extra method for that
            // but we'd also need to be careful about the registeredHere boolean
            return new HandleLookupDto(strippedHandle, optDomain, localLookup, false);
        }

        // We don't know the handle, fail
        throw new PublicKeyLookupFailed(handle);
    }

    // TODO: Potentially enforce having done an account-export within 7 days of trying to delete the account to avoid unwanted data loss
    @DeleteMapping("/delete")
    @PreAuthorize("hasRole('ROLE_REGISTERED_USER')")
    @DocEndpoint(summary = "Deletes the current User Account", description = "This Endpoint allows a user to delete their account. It will remove all associated data and identities. <br>This is a hard delete, do NOT expect to be able to recover your account without a backup afterwards!")
    public void deleteUser(@AuthenticationPrincipal GoofyAuthUser auth) {
        log.info("User {} requested account deletion", auth.getHandle());
        userRepository.deleteByHandle(auth.getHandle());
    }

    // Update generic User Info
    // - Custom Frontend URL

    // Set/Update external Handle Information (for example the domain of the user)
    // Would be good to have an extra table that has every user and identity ever registered (just the handle) + information if they have moved FIDS domains
    // Additionally support moving a singular identity handle -> shouldn't be too hard, just have to watch out in the request I guess
    // Additionally add a custom Fids Exception everywhere where it's needed to indicate an Identity/Account was moved
    // Move Account (Would be the same as update external handle information?)
    // Would also need to affect all identities of the user

    // Get Storage Details / Stats

    // Get Complete Account Export (What about Tables / Buckets)
    // Import FIDS Data
    // Should maybe be a two-step process like delete, because you'd replace all your old data
    // For clients there'll be two options of importing an export (backup or when moving FIDS), either direct import using the same keypair for registration
    // - or decrypting and re-encrypting everything before importing it

    // Deactivate Handle (Highly specific, needs more thought put into it)

    // You should also be able to move identities to a different identity, e.g. if you change your handle (because maybe you changed to a post quantum cryptography algo and now have a new keypair/identity)
}
