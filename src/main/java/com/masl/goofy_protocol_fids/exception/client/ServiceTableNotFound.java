package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.SERVICE_TABLE_NOT_FOUND, detailFields = {"tableUuid"})
public class ServiceTableNotFound extends BaseClientFidsException {
    public ServiceTableNotFound(String tableUuid) {
        super("Service Table with UUID \"" + tableUuid + "\" not found", Map.of("tableUuid", tableUuid));
    }
}