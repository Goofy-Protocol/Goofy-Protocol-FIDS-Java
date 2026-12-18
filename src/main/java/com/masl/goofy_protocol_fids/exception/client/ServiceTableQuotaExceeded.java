package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_QUOTA_EXCEEDED, detailFields = {"quotaName"}, description = "Service Table Entry had Quota exceeded! QuotaNames: `tableMaxDbSize`, `tableMaxFieldSize`, `tableMaxTables`, `tableMaxCols`, `tableMaxRows`, `tableMaxPermissionCount`, `generalMaxNameSize`, `tableQueryMaxResultCount`, `tableQueryMaxConditionCount`, `tableQueryMaxQueryLength`")
public class ServiceTableQuotaExceeded extends BaseClientFidsException {
    public ServiceTableQuotaExceeded(String quotaName) {
        super("Service Table Entry had Quota \"" + quotaName + "\" exceeded!", Map.of("quotaName", quotaName));
    }
}