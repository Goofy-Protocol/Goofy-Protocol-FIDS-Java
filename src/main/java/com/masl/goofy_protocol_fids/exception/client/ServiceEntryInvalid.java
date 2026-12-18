package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_ENTRY_INVALID)
public class ServiceEntryInvalid extends BaseClientFidsException {
    public ServiceEntryInvalid() {
        super("Service Entry is not Valid");
    }
}
