package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.IDENTITY_ENTRY_INVALID)
public class IdentityEntryInvalid extends BaseClientFidsException {
    public IdentityEntryInvalid() {
        super("Identity Entry is not Valid");
    }
}
