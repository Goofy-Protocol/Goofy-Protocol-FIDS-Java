package com.masl.goofy_protocol_fids.exception.base.swagger;

import java.util.Map;

// This is the internal FidsErrorDto used to generate the Swagger Schema
public record FidsErrorDto(
        int errorCode,
        String message,
        Map<String,Object> details
) {}
