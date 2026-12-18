package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(httpStatus = 405, errorCode = AllClientErrorCodes.REGISTRATION_NOT_ALLOWED)
public class RegistrationNotAllowed extends BaseClientFidsException {
    public RegistrationNotAllowed() {
        super("Registrations are not allowed");
    }
}
