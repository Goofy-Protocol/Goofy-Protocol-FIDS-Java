package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(httpStatus = 413, errorCode = AllClientErrorCodes.CONTENT_TOO_LARGE, description = "This means that the content/payload sent to the server is too large.")
public class ContentTooLarge extends BaseClientFidsException {
    public ContentTooLarge() {
        super("Content/Payload too large");
    }
}
