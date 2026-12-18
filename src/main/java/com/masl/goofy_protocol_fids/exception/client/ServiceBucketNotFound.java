package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFisException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FisHttpErrorCode;

import java.util.Map;

@FisHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.SERVICE_BUCKET_NOT_FOUND, detailFields = {"fileUuid"})
public class ServiceBucketNotFound extends BaseClientFisException {
    public ServiceBucketNotFound(String fileUuid) {
        super("Service Bucket with File UUID \"" + fileUuid + "\" not found", Map.of("fileUuid", fileUuid));
    }
}