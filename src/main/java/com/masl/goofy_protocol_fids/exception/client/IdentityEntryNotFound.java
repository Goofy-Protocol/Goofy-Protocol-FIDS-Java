package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.IDENTITY_ENTRY_NOT_FOUND, detailFields = {"handle"})
public class IdentityEntryNotFound extends BaseClientFidsException {
    public IdentityEntryNotFound(String handle) {
        super("Identity Entry for \"" + handle + "\" not found", Map.of("handle", handle));
    }
}
