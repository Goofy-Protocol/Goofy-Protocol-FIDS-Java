package com.masl.goofy_protocol_fids.exception.base;

import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 400)
public class BaseClientFidsException extends BaseClassFidsException {
    public BaseClientFidsException(String message, Map<String, Object> errorDetails) {
        super(message, errorDetails);
    }

    public BaseClientFidsException(String message) {
        super(message);
    }
}
