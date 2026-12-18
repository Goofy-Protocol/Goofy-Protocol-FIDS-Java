package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.INVALID_REGISTER_CODE, detailFields = {"code"})
public class InvalidRegisterCode extends BaseClientFidsException {
    public InvalidRegisterCode(String code) {
        super("Invalid register code: " + code, Map.of("code", code));
    }
}
