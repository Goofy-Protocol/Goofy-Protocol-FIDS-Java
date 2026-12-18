package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.GENERIC_NOT_FOUND, detailFields = {"id"}, description = "The provided ID does not exist.")
public class GenericNotFound extends BaseClientFidsException {
    public GenericNotFound(Long id) {
        super("ID not found: " + id, Map.of("id", id));
    }
}
