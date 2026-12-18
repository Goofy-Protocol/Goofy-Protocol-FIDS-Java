package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_ENTRY_INVALID, detailFields = {"reason"})
public class ServiceTableEntryInvalid extends BaseClientFidsException {
    public ServiceTableEntryInvalid(String reason) {
        super("Service Table Entry is invalid: " + reason, Map.of("reason", reason));
    }
}