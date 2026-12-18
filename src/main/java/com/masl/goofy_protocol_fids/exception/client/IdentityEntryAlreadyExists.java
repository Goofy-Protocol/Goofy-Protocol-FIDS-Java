package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.IDENTITY_ENTRY_ALREADY_EXISTS, detailFields = {"handle"})
public class IdentityEntryAlreadyExists extends BaseClientFidsException {
    public IdentityEntryAlreadyExists(String handle) {
        super("Identity Entry for \"" + handle + "\" already exists", Map.of("handle", handle));
    }
}
