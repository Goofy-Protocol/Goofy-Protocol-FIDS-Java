package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.INVALID_PUBLIC_KEY, description = "This means that a Public Key is invalid.")
public class InvalidPublicKey extends BaseClientFidsException {
    public InvalidPublicKey() {
        super("Invalid public key");
    }
}
