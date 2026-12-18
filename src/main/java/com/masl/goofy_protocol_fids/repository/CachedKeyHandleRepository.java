package com.masl.goofy_protocol_fids.repository;

import com.masl.goofy_protocol_fids.entity.CachedKeyHandleEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CachedKeyHandleRepository extends JpaRepository<CachedKeyHandleEntry, String> {
}
