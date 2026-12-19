package com.masl.goofy_protocol_fids.properties;

import com.masl.goofy_protocol_commons.properties.BaseGeneralProperties;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.net.URI;

// TODO: Add sensible default values or error early
@Data
@EqualsAndHashCode(callSuper = true)
@ConfigurationProperties(prefix = "goofy.general")
public class GeneralProperties extends BaseGeneralProperties {
    public final static String version = "0.7.1";

    // https://fids.rocc.systems -> fids.rocc.systems
    // http://localhost:8080 -> localhost:8080
    // https://fids.rocc.systems/abc -> fids.rocc.systems
    public String getDomain() {
        URI uri = URI.create(url);
        String host = uri.getHost();

        // Return with/without Port
        int port = uri.getPort();
        return (port == -1) ? host : host + ":" + port;
    }

    public String getDomainHost() {
        URI uri = URI.create(url);
        return uri.getHost();
    }
}
