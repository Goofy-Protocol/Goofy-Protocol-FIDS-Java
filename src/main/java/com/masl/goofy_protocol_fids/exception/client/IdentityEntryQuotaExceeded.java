package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.IDENTITY_ENTRY_QUOTA_EXCEEDED, detailFields={"quota"})
public class IdentityEntryQuotaExceeded extends BaseClientFidsException {
    public IdentityEntryQuotaExceeded(int quota) {
        super("Identity Entry Quota of " + quota + " exceeded!", Map.of("quota", quota));
    }
}
