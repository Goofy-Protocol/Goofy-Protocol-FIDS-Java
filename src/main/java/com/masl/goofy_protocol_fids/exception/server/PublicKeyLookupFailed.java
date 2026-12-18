package com.masl.goofy_protocol_fids.exception.server;

import com.masl.goofy_protocol_fids.exception.base.BaseServerFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllServerErrorCodes.PUBLIC_KEY_LOOKUP_FAILED, detailFields = {"handle"})
public class PublicKeyLookupFailed extends BaseServerFidsException {
    public PublicKeyLookupFailed(String handle) {
        super("Public key lookup failed for handle: " + handle, Map.of("handle", handle));
    }
}
