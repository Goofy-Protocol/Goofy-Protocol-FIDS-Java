package com.masl.goofy_protocol_fids.exception.server;

import com.masl.goofy_protocol_fids.exception.base.BaseServerFidsException;
import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

@FidsHttpErrorCode(errorCode = AllServerErrorCodes.SERVICE_TABLE_LOCKED, detailFields = {"tableUuid"}, description = "This Error indicates that the Table is currently locked and can only be accessed with a Lock Token or once the Lock has been released / has expired. <br>The client is encouraged to retry the request after waiting a bit.")
public class ServiceTableLocked extends BaseServerFidsException {
    public ServiceTableLocked(String tableUuid) {
        super("Table with UUID \"" + tableUuid + "\" is currently locked!", Map.of("tableUuid", tableUuid));
    }
}