package com.masl.goofy_protocol_fids.auth;

import com.masl.goofy_protocol_commons.auth.BaseGoofyAuth;
import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthUser;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import com.masl.goofy_protocol_fids.config.ROLES;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;

public class GoofyAuth extends BaseGoofyAuth {
    private final boolean isIdentity;
    private final boolean isAdmin;
    private final boolean isUser;
    private final boolean isRestricted;

    public GoofyAuth() {
        super();
        isIdentity = false;
        isAdmin = false;
        isUser = false;
        isRestricted = false;
        isAuthenticated = false;
    }

    public GoofyAuth(SignedRequest signedRequest, boolean isIdentity, boolean isUser, boolean isAdmin, boolean isRestricted) {
        this.isIdentity = isIdentity;
        this.isUser = isUser;
        this.isAdmin = isAdmin;
        this.isRestricted = isRestricted;

        var authorities = new ArrayList<GrantedAuthority>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.OUTSIDE_ENTITY));
        if (isIdentity)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.REGISTERED_IDENTITY));
        if (isUser)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.REGISTERED_USER));
        if (isAdmin)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.ADMIN));
        if (isRestricted)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.RESTRICTED));

        super(signedRequest, authorities);
    }

    @Override
    public BaseGoofyAuthUser createAuthUser() {
        return new GoofyAuthUser(signedRequest.handle(), isIdentity, isUser, isAdmin, isRestricted, signedRequest);
    }
}
