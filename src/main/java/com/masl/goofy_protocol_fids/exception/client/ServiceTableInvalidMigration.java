package com.masl.goofy_protocol_fids.exception.client;

import com.masl.goofy_protocol_fids.exception.base.BaseClientFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllClientErrorCodes.SERVICE_TABLE_INVALID_MIGRATION, detailFields = {"tableUuid", "reason"})
public class ServiceTableInvalidMigration extends BaseClientFidsException {
    public ServiceTableInvalidMigration(String tableUuid, String reason) {
        super("Service Table with UUID \"" + tableUuid + "\" has invalid migration: " + reason, Map.of("tableUuid", tableUuid, "reason", reason));
    }
}