package com.masl.goofy_protocol_fids.dto.request;

import com.masl.goofy_protocol_fids.entity.FieldSize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneralReportDto {
    @NotBlank
    @Size(max = FieldSize.TITLE_LEN)
    private String title;

    @NotBlank
    @Size(max = FieldSize.NORMAL_TEXT_LEN)
    private String description;

    @NotBlank
    @Size(max = FieldSize.SHORT_TEXT_LEN)
    private String contact;
}
