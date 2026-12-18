package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.LOGIN_ENTRY_ALREADY_EXISTS, detailFields = {"usernameHash"})
public class LoginEntryAlreadyExists extends BaseClientFidsException {
    public LoginEntryAlreadyExists(String usernameHash) {
        super("Login Entry for \"" + usernameHash + "\" already exists", Map.of("usernameHash", usernameHash));
    }
}
