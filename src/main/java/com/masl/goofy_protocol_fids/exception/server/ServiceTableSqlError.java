package com.masl.goofy_protocol_fids.exception.server;

import com.masl.goofy_protocol_fids.exception.base.BaseServerFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllServerErrorCodes.SERVICE_TABLE_SQL_ERROR, detailFields = {"tableUuid", "errorMessage"})
public class ServiceTableSqlError extends BaseServerFidsException {
    public ServiceTableSqlError(String tableUuid, String errorMessage) {
        super("Service Table with UUID \"" + tableUuid + "\" encountered an SQL Error: " + errorMessage, Map.of("tableUuid", tableUuid, "errorMessage", errorMessage));
    }
}