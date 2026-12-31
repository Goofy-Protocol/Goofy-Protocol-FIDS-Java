package com.masl.goofy_protocol_fids.rest.storage;

import com.masl.goofy_protocol_fids.auth.GoofyAuthUser;
import com.masl.goofy_protocol_commons.dto.fids.response.LoginStorageEntryDto;
import com.masl.goofy_protocol_fids.entity.LoginStorageEntry;
import com.masl.goofy_protocol_fids.entity.User;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocEndpoint;
import com.masl.goofy_protocol_commons.exception.fids.client.LoginEntryAlreadyExists;
import com.masl.goofy_protocol_commons.exception.fids.client.LoginEntryInvalid;
import com.masl.goofy_protocol_commons.exception.fids.client.LoginEntryNotFound;
import com.masl.goofy_protocol_fids.repository.LoginStorageEntryRepository;
import com.masl.goofy_protocol_fids.repository.UserRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/fids-api/login-storage")
@Tag(name = "Login Storage", description = "Endpoints relating to Logging in using a username/pasword and retrieving the encrypted Keypair.<br>Each registered user can have one entry with a chosen username (if available) and can store text data in it. <br>The entry can be looked up publicly with the username as the key. The usernames should always be hashed beforehand!<br>It's intended for users to symmetrically encrypt their keypair with a password and store that in this storage.")
public class LoginStorageEndpoint {
    private final LoginStorageEntryRepository entryRepository;
    private final UserRepository userRepository;

    public LoginStorageEndpoint(LoginStorageEntryRepository loginStorageEntryRepository, UserRepository userRepository) {
        this.entryRepository = loginStorageEntryRepository;
        this.userRepository = userRepository;
    }

    // TODO: Rate Limit
    @PostMapping("/{usernameHash}")
    @PreAuthorize("hasRole('ROLE_REGISTERED_USER') and not hasRole('ROLE_RESTRICTED')")
    @DocEndpoint(summary = "Sets a Login Entry for a Username Hash", description = "If the Username is available, it deletes all previous Entries by the User/Handle and sets the Login Entry for the Username Hash.<br>The Data will be stored in Plaintext so the User needs to encrypt it!")
    public void setEntry(@PathVariable String usernameHash, @Valid @RequestBody String encKeypair, @AuthenticationPrincipal GoofyAuthUser auth) throws LoginEntryAlreadyExists, LoginEntryInvalid {
        LoginStorageEntry oldEntry = entryRepository.findByUsernameHash(usernameHash);
        if (oldEntry != null && !oldEntry.getCreatedBy().getHandle().equals(auth.getHandle()))
            throw new LoginEntryAlreadyExists(usernameHash);

        entryRepository.deleteAllByCreatedByHandle(auth.getHandle());

        try {
            User user = userRepository.findByHandle(auth.getHandle());

            LoginStorageEntry entry = new LoginStorageEntry();
            entry.setUsernameHash(usernameHash);
            entry.setEncKeypair(encKeypair);
            entry.setCreatedBy(user);
            entry.setCreatedAt(Instant.now());
            entryRepository.save(entry);
        } catch (Exception e) {
            throw new LoginEntryInvalid();
        }
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ROLE_REGISTERED_USER') and not hasRole('ROLE_RESTRICTED')")
    @DocEndpoint(summary = "Deletes all Login Entries for the current User/Handle")
    public void deleteEntry(@AuthenticationPrincipal GoofyAuthUser auth) {
        entryRepository.deleteAllByCreatedByHandle(auth.getHandle());
    }

    // TODO: Rework this, so that when setting and getting entries, a hash of PARTS of the password get transmitted too
    //       This should make this safer from brute forcing attacks. Of course the client should NEVER transmit the password. Ideally it would be
    //       a deterministically random part of the password that gets hashed a lot (pbkdf2)
    //       and that gets used as a "2nd Factor" to access the public entry.
    @GetMapping("/{usernameHash}")
    @DocEndpoint(summary = "Gets the Entry from a Username Hash")
    public String getEntry(@PathVariable String usernameHash) throws LoginEntryNotFound {
        LoginStorageEntry entry = entryRepository.findByUsernameHash(usernameHash);
        if (entry == null)
            throw new LoginEntryNotFound(usernameHash);
        return entry.getEncKeypair();
    }

    // Get All Login Storage Entries
    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DocEndpoint(summary = "Gets all Login Storage Entries")
    public List<LoginStorageEntryDto> getAllEntries() {
        return entryRepository.findAll().stream().map(entry -> new LoginStorageEntryDto(
                entry.getUsernameHash(),
                entry.getEncKeypair(),
                entry.getCreatedBy().getHandle(),
                entry.getCreatedAt()
        )).toList();
    }

    // Delete Login Storage Entry
    @DeleteMapping("/{usernameHash}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DocEndpoint(summary = "Deletes a Login Storage Entry by Username Hash")
    public void deleteEntryByUsernameHash(@PathVariable String usernameHash) {
        entryRepository.deleteByUsernameHash(usernameHash);
    }
}
