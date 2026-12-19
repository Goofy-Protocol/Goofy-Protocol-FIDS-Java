package com.masl.goofy_protocol_fids.crypto;

import com.masl.goofy_protocol_commons.crypto.SimpleBaseHandleHelper;
import com.masl.goofy_protocol_fids.entity.CachedKeyHandleEntry;
import com.masl.goofy_protocol_fids.entity.IdentityStorageEntry;
import com.masl.goofy_protocol_fids.entity.User;
import com.masl.goofy_protocol_fids.properties.GeneralProperties;
import com.masl.goofy_protocol_fids.repository.CachedKeyHandleRepository;
import com.masl.goofy_protocol_fids.repository.IdentityStorageEntryRepository;
import com.masl.goofy_protocol_fids.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class HandleHelper extends SimpleBaseHandleHelper {
    private final CachedKeyHandleRepository cachedKeyHandleRepository;
    private final UserRepository userRepository;
    private final IdentityStorageEntryRepository identityRepository;

    public HandleHelper(CachedKeyHandleRepository cachedKeyHandleRepository, UserRepository userRepository, IdentityStorageEntryRepository identityRepository, GeneralProperties generalProperties) {
        super(generalProperties);
        this.cachedKeyHandleRepository = cachedKeyHandleRepository;
        this.userRepository = userRepository;
        this.identityRepository = identityRepository;
    }

    @Override
    public Map<String, String> loadPersistedKeyToHandleMapCache() {
        // TODO: Add pruning of old entries if the table has exceeded a certain amount of entries

        return cachedKeyHandleRepository.findAll().stream()
                .collect(Collectors.toMap(
                        CachedKeyHandleEntry::getPubSplitKey,
                        CachedKeyHandleEntry::getHandle,
                        (_, b) -> b));
    }

    @Override
    public Map<String, String> loadUserKeyToHandleMap() {
        Map<String, String> resMap = new HashMap<>();

        resMap.putAll(userRepository.findAll().stream()
                .collect(Collectors.toMap(
                        User::getPubSplitKey,
                        User::getHandle,
                        (_, b) -> b)));

        resMap.putAll(identityRepository.findAll().stream()
                .collect(Collectors.toMap(
                        IdentityStorageEntry::getPubSplitKey,
                        IdentityStorageEntry::getHandle,
                        (_, b) -> b)));

        return resMap;
    }

    @Override
    public boolean addPersistedKeyToHandleMapping(String pubSplitKey, String handle) {
        cachedKeyHandleRepository.save(new CachedKeyHandleEntry(pubSplitKey, handle, Instant.now()));
        return true;
    }

    @Override
    public String tryGetPubSplitKeyFromUser(String strippedHandle) {
        // Check internal Storage / DBs for potential Mappings
        User maybeUser = userRepository.findByHandle(strippedHandle);
        if (maybeUser != null)
            return maybeUser.getPubSplitKey();

        IdentityStorageEntry identity = identityRepository.findByHandle(strippedHandle);
        if (identity != null)
            return identity.getPubSplitKey();

        return null;
    }

    @Override
    public String tryGetDomainFromCache(String handle) {
        // Does nothing here
        return null;
    }
}
