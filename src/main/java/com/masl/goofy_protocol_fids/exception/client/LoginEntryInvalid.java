package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.LOGIN_ENTRY_INVALID)
public class LoginEntryInvalid extends BaseClientFidsException {
    public LoginEntryInvalid() {
        super("Login Entry is not Valid");
    }
}
