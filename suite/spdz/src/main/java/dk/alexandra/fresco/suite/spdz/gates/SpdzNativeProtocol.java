package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.framework.NativeProtocol;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.suite.spdz.SpdzResourcePool;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public abstract class SpdzNativeProtocol<OutputT> implements NativeProtocol<OutputT, SpdzResourcePool> {

    byte[] sendBroadcastValidation(MessageDigest dig, Network network, byte[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] sendAndReset(MessageDigest dig, Network network) {
        byte[] digest = dig.digest();
        dig.reset();
        network.sendToAll(digest);
        return digest;
    }

    boolean receiveBroadcastValidation(Network network, byte[] digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
