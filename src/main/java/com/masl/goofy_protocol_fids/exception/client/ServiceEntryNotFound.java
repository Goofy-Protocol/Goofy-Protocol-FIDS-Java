package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFisException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FisHttpErrorCode;

import java.util.Map;

@FisHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.SERVICE_ENTRY_NOT_FOUND, detailFields = {"uuid"})
public class ServiceEntryNotFound extends BaseClientFisException {
    public ServiceEntryNotFound(String uuid) {
        super("Service Entry for \"" + uuid + "\" not found", Map.of("uuid", uuid));
    }
}
