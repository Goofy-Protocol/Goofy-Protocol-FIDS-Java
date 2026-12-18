package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.HANDLE_NOT_FOUND, detailFields = {"handle"})
public class HandleNotFound extends BaseClientFidsException {
    public HandleNotFound(String handle) {
        super("User with Handle \"" + handle + "\" not found", Map.of("handle", handle));
    }
}
