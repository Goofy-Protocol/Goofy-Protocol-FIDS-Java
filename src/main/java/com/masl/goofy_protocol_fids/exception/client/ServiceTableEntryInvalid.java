package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFisException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FisHttpErrorCode;

import java.util.Map;

@FisHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_ENTRY_INVALID, detailFields = {"reason"})
public class ServiceTableEntryInvalid extends BaseClientFisException {
    public ServiceTableEntryInvalid(String reason) {
        super("Service Table Entry is invalid: " + reason, Map.of("reason", reason));
    }
}