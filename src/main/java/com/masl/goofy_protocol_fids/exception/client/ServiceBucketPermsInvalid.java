package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_BUCKET_PERMS_INVALID)
public class ServiceBucketPermsInvalid extends BaseClientFidsException {
    public ServiceBucketPermsInvalid() {
        super("Service Bucket Permissions are invalid");
    }
}
