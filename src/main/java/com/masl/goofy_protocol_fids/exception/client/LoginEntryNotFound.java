package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.LOGIN_ENTRY_NOT_FOUND, detailFields = {"usernameHash"})
public class LoginEntryNotFound extends BaseClientFidsException {
    public LoginEntryNotFound(String usernameHash) {
        super("Login Entry for \"" + usernameHash + "\" not found", Map.of("usernameHash", usernameHash));
    }
}
