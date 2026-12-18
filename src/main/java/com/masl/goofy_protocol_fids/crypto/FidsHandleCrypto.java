package com.masl.goofy_protocol_fids.crypto;

import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import org.springframework.stereotype.Component;

@Component
public class FidsHandleCrypto extends HandleCrypto {
    public FidsHandleCrypto(HandleHelper handleHelper) {
        super(handleHelper);
    }
}
