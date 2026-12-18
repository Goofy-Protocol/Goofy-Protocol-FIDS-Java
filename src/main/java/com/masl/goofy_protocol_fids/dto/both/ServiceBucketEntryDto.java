package com.masl.goofy_protocol_fids.dto.both;

import com.masl.goofy_protocol_fids.config.CacheDuration;
import com.masl.goofy_protocol_fids.entity.FieldSize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceBucketEntryDto {
    @NotBlank
    @Size(max = FieldSize.GENERIC_CODE_LEN)
    private String fileUuid;

    @NotBlank
    @Size(max = FieldSize.SHORT_TEXT_LEN)
    private String contentType;

    @NotBlank
    @Size(max = FieldSize.SHORT_TEXT_LEN)
    private String filename;

    @NotNull
    private CacheDuration cacheDuration;

    private Long contentSize;

    private Instant createdAt;

    @NotNull
    private String[] handlesWithReadPerms;

    @NotNull
    private String[] handlesWithWritePerms;
}
