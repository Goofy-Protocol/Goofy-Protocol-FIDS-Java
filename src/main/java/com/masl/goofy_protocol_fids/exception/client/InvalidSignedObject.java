package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.INVALID_SIGNED_OBJECT, description = "This means that a Signature for an Object is invalid.")
public class InvalidSignedObject extends BaseClientFidsException {
    public InvalidSignedObject() {
        super("Invalid signature for object");
    }
}
