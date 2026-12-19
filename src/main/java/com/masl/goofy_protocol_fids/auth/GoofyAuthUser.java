package com.masl.goofy_protocol_fids.auth;

import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthUser;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter @Setter
public class GoofyAuthUser extends BaseGoofyAuthUser {
    private Boolean identity;
    private Boolean user;
    private Boolean admin;
    private Boolean restricted;

    public GoofyAuthUser(String handle, Boolean isIdentity, Boolean isUser, Boolean isAdmin, Boolean isRestricted, SignedRequest signedRequest) {
        this.handle = handle;
        this.signedRequest = signedRequest;
        this.identity = isIdentity;
        this.user = isUser;
        this.admin = isAdmin;
        this.restricted = isRestricted;
    }
}
