package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_QUERY_INVALID, detailFields = {"reason"})
public class ServiceTableQueryInvalid extends BaseClientFidsException {
    public ServiceTableQueryInvalid(String reason) {
        super("Service Table Query is invalid: " + reason, Map.of("reason", reason));
    }
}