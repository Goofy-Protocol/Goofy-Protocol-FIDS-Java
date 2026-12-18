package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_LOCK_REQUEST_INVALID, detailFields = {"tableUuid"})
public class ServiceTableLockRequestInvalid extends BaseClientFidsException {
    public ServiceTableLockRequestInvalid(String tableUuid) {
        super("Lock Request for Service Table with UUID \"" + tableUuid + "\" invalid", Map.of("tableUuid", tableUuid));
    }
}