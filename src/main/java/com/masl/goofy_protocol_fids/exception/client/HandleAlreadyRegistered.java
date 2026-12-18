package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.HANDLE_ALREADY_REGISTERED, detailFields = {"handle"})
public class HandleAlreadyRegistered extends BaseClientFidsException {
    public HandleAlreadyRegistered(String handle) {
        super("Handle already registered: " + handle, Map.of("handle", handle));
    }
}
