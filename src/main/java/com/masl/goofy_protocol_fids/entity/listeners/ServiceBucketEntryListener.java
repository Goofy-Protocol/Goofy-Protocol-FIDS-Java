package com.masl.goofy_protocol_fids.entity.listeners;

import com.masl.goofy_protocol_fids.entity.ServiceBucketEntry;
import com.masl.goofy_protocol_fids.service.UserBucketService;
import jakarta.persistence.PreRemove;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class ServiceBucketEntryListener {
    private final UserBucketService userBucketService;

    public ServiceBucketEntryListener(UserBucketService userBucketService) {
        this.userBucketService = userBucketService;
        log.debug("ServiceBucketEntryListener initialized");
    }

    @PreRemove
    public void deleteEntryHandler(ServiceBucketEntry entry) throws IOException {
        log.info("Deleting ServiceBucketEntry with UUID: {}", entry.getFileUuid());
        userBucketService.deleteBucketEntry(entry.getLinkedServiceEntry(), entry.getFileUuid());
    }
}
