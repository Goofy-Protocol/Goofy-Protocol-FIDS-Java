package com.masl.goofy_protocol_fids.crypto;

import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import org.springframework.stereotype.Component;

@Component
public class FisHandleCrypto extends HandleCrypto {
    public FisHandleCrypto(HandleHelper handleHelper) {
        super(handleHelper);
    }
}
