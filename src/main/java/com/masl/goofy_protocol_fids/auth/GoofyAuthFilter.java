package com.masl.goofy_protocol_fids.auth;

import com.masl.goofy_protocol_commons.auth.BaseGoofyAuth;
import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthFilter;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import com.masl.goofy_protocol_fids.crypto.FidsHandleCrypto;
import com.masl.goofy_protocol_fids.entity.IdentityStorageEntry;
import com.masl.goofy_protocol_fids.entity.User;
import com.masl.goofy_protocol_fids.repository.IdentityStorageEntryRepository;
import com.masl.goofy_protocol_fids.repository.UserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Component
public class GoofyAuthFilter extends BaseGoofyAuthFilter {
    private final UserRepository userRepository;
    private final IdentityStorageEntryRepository identityRepository;

    public GoofyAuthFilter(FidsHandleCrypto handleCrypto, UserRepository userRepository, IdentityStorageEntryRepository identityRepository, Environment env,
                           @Value("${goofy.auth.max-request-bytes}") int maxRequestBytes,
                           @Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver) {
        super(handleCrypto, env, maxRequestBytes, resolver);
        this.userRepository = userRepository;
        this.identityRepository = identityRepository;
    }

    @Override
    public BaseGoofyAuth createGuestAuth() {
        return new GoofyAuth();
    }

    @Override
    public BaseGoofyAuth createAuthFromRequest(SignedRequest req, String strippedHandle) {
        User user = userRepository.findByHandle(req.handle());

        boolean isIdentity = user != null; // Could have the Role be exclusive, but I'd rather explicitly check against it in the respective Endpoints to avoid misunderstandings
        boolean isUser = user != null;
        boolean isAdmin = user != null && user.isAdmin();
        boolean isRestricted = user != null && !user.isAdmin() && user.isRestricted();

        // Check if it's a Registered Identity
        if (!isUser) {
            IdentityStorageEntry identity = identityRepository.findByHandle(req.handle());
            isIdentity = identity != null;
        }

        return new GoofyAuth(req, isIdentity, isUser, isAdmin, isRestricted);
    }

    @Override
    public void updateDomainOfCachedKeyEntry(String strippedHandle, String handleWithDomain) {
        // Doesn't do anything here
    }
}
