package com.masl.goofy_protocol_fids.entity.listeners;

import com.masl.goofy_protocol_fids.entity.ServiceEntry;
import com.masl.goofy_protocol_fids.service.UserBucketService;
import com.masl.goofy_protocol_fids.service.UserDbService;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PrePersist;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.sql.SQLException;

@Slf4j
@Component
public class ServiceEntryListener {
    private final UserDbService userDbService;
    private final UserBucketService userBucketService;

    public ServiceEntryListener(UserDbService userDbService, UserBucketService userBucketService) {
        this.userDbService = userDbService;
        this.userBucketService = userBucketService;
        log.debug("ServiceEntryListener initialized");
    }

    @PrePersist
    public void initEntryHandler(ServiceEntry entry) throws IOException, SQLException {
        log.info("Creating ServiceEntry: {}", entry.getUuid());
        userDbService.createEntry(entry);
        userBucketService.createEntry(entry);
    }

    @PostRemove
    public void deleteEntryHandler(ServiceEntry entry) throws IOException {
        log.info("Deleting ServiceEntry: {}", entry.getUuid());
        userDbService.deleteEntry(entry);
        userBucketService.deleteEntry(entry);
    }
}
