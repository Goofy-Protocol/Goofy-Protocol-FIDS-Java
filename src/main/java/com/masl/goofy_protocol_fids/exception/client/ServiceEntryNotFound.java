package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.SERVICE_ENTRY_NOT_FOUND, detailFields = {"uuid"})
public class ServiceEntryNotFound extends BaseClientFidsException {
    public ServiceEntryNotFound(String uuid) {
        super("Service Entry for \"" + uuid + "\" not found", Map.of("uuid", uuid));
    }
}
