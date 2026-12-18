package com.masl.goofy_protocol_fids.repository;

import com.masl.goofy_protocol_fids.entity.ServerKeypair;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServerKeypairRepository extends JpaRepository<ServerKeypair, String> {
}
