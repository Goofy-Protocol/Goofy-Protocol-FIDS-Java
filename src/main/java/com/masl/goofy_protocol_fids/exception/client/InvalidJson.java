package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.INVALID_JSON, detailFields = {"json"}, description = "The provided JSON is invalid and cannot be parsed.")
public class InvalidJson extends BaseClientFidsException {
    public InvalidJson(String json) {
        super("Invalid JSON: " + json, Map.of("json", json));
    }
}
