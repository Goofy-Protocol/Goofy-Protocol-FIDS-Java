package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.SERVICE_BUCKET_NOT_FOUND, detailFields = {"fileUuid"})
public class ServiceBucketNotFound extends BaseClientFidsException {
    public ServiceBucketNotFound(String fileUuid) {
        super("Service Bucket with File UUID \"" + fileUuid + "\" not found", Map.of("fileUuid", fileUuid));
    }
}