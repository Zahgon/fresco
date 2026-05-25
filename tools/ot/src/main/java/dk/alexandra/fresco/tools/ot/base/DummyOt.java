package dk.alexandra.fresco.tools.ot.base;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.StrictBitVector;

/**
 * Implementation for testing and proof-of-concept protocols. This class carries
 * out an INSECURE OT.
 */
public class DummyOt implements Ot {

    private final int otherId;

    private final Network network;

    /**
     * Construct an insecure dummy OT object based on a real network.
     *
     * @param otherId
     *          The ID of the other party
     * @param network
     *          The network to use
     */
    public DummyOt(int otherId, Network network) {
        this.otherId = otherId;
        this.network = network;
    }

    @Override
    public StrictBitVector receive(boolean choiceBit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void send(StrictBitVector messageZero, StrictBitVector messageOne) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
