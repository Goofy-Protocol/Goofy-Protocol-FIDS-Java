package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.REGISTRATION_CODE_ALREADY_USED, detailFields = {"code"})
public class RegistrationCodeAlreadyUsed extends BaseClientFidsException {
    public RegistrationCodeAlreadyUsed(String code) {
        super("Code already used: " + code, Map.of("code", code));
    }
}
