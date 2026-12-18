package com.masl.goofy_protocol_fids;

import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import com.masl.goofy_protocol_core.crypto.connected.HandleCryptoHelper;

import java.util.List;
import java.util.Map;

public class IsolatedHandleHelper implements HandleCryptoHelper {
    @Override
    synchronized public List<String> loadWordList() {
        return HandleCrypto.loadWordListFromResources();
    }

    @Override
    public Map<String, String> loadPersistedKeyToHandleMapCache() {
        return Map.of();
    }

    @Override
    public boolean addPersistedKeyToHandleMapping(String pubSplitKey, String handle) {
        return false;
    }

    @Override
    public Map<String, String> loadUserKeyToHandleMap() {
        return Map.of();
    }

    @Override
    public String lookupPubSplitKeyForHandleExternally(String handle) {return null;}
}
