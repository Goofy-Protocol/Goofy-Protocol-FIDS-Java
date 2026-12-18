package com.masl.goofy_protocol_fids.exception.server;

import com.masl.goofy_protocol_fids.exception.base.BaseServerFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllServerErrorCodes.SERVICE_BUCKET_FILE_ERROR)
public class ServiceBucketFileError extends BaseServerFidsException {
    public ServiceBucketFileError() {
        super("An Error with the Service Bucket File occurred");
    }
}
