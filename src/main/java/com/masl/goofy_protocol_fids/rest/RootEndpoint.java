package com.masl.goofy_protocol_fids.rest;

import com.masl.goofy_protocol_fids.properties.GeneralProperties;
import com.masl.goofy_protocol_commons.rest.BaseRootEndpoint;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@Hidden
public class RootEndpoint extends BaseRootEndpoint {
    public RootEndpoint(GeneralProperties generalProperties) {
        super(generalProperties);
    }
}
