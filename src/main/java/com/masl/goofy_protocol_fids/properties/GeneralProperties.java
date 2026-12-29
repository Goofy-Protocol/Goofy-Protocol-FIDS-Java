package com.masl.goofy_protocol_fids.properties;

import com.masl.goofy_protocol_commons.properties.BaseGeneralProperties;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;

// TODO: Add sensible default values or error early
@Data
@EqualsAndHashCode(callSuper = true)
@ConfigurationProperties(prefix = "goofy.general")
public class GeneralProperties extends BaseGeneralProperties {
    public final static String version = "0.7.2";
}
