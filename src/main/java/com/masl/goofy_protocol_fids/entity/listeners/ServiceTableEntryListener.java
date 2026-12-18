package com.masl.goofy_protocol_fids.entity.listeners;

import com.masl.goofy_protocol_fids.entity.ServiceTableEntry;
import com.masl.goofy_protocol_fids.service.UserDbService;
import jakarta.persistence.PreRemove;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.sql.SQLException;

@Slf4j
@Component
public class ServiceTableEntryListener {
    private final UserDbService userDbService;

    public ServiceTableEntryListener(UserDbService userDbService) {
        this.userDbService = userDbService;
        log.debug("ServiceTableEntryListener initialized");
    }

    @PreRemove
    public void deleteEntryHandler(ServiceTableEntry entry) throws SQLException {
        log.info("Deleting ServiceTableEntry with UUID: {} and Name: {}", entry.getTableUuid(), entry.getTableName());
        userDbService.deleteTableEntry(entry.getLinkedServiceEntry(), entry.getTableUuid());
    }
}
