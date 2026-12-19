package com.masl.goofy_protocol_fids.properties;

import com.masl.goofy_protocol_commons.properties.BaseRegisterProperties;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;

// TODO: Add sensible default values or error early
@Data
@EqualsAndHashCode(callSuper = true)
@ConfigurationProperties(prefix = "goofy.register")
public class RegisterProperties extends BaseRegisterProperties {
}
