package com.masl.goofy_protocol_fids.repository;

import com.masl.goofy_protocol_fids.entity.UserQuotas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserQuotasRepository extends JpaRepository<UserQuotas, String> {
    UserQuotas findByUserHandle(String userHandle);
    void deleteByUserHandle(String userHandle);
}
