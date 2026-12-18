package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.INVALID_PUBLIC_KEY_HANDLE_MAPPING, detailFields={"handle", "pubSplitKey"}, description = "This means that a Public Key does not correctly map to the provided handle.")
public class NotMatchingPublicKey extends BaseClientFidsException {
    public NotMatchingPublicKey(String handle, String pubSplitKey) {
        super("Invalid public key mapping for: " + handle, Map.of("handle", handle, "pubSplitKey", pubSplitKey));
    }
}
