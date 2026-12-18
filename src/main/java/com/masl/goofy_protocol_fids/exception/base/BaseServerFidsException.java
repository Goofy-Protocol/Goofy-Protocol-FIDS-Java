package com.masl.goofy_protocol_fids.exception.base;

import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 500)
public class BaseServerFidsException extends BaseClassFidsException {
    public BaseServerFidsException(String message, Map<String, Object> errorDetails) {
        super(message, errorDetails);
    }

    public BaseServerFidsException(String message) {
        super(message);
    }
}
