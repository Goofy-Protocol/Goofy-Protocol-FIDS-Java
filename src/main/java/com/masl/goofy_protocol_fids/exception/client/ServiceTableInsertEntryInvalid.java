package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_INSERT_ENTRY_INVALID, detailFields = {"reason"})
public class ServiceTableInsertEntryInvalid extends BaseClientFidsException {
    public ServiceTableInsertEntryInvalid(String reason) {
        super("Service Table Insert Entry is invalid: " + reason, Map.of("reason", reason));
    }
}