package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_BUCKET_QUOTA_EXCEEDED, detailFields = {"quotaName"}, description = "Service Bucket Entry had Quota exceeded! QuotaNames: `maxItemSize`, `maxBucketSize`, `maxItemCount`")
public class ServiceBucketQuotaExceeded extends BaseClientFidsException {
    public ServiceBucketQuotaExceeded(String quotaName) {
        super("Service Bucket Entry had Quota \"" + quotaName + "\" exceeded!", Map.of("quotaName", quotaName));
    }
}