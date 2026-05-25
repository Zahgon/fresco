package dk.alexandra.fresco.framework.sce.evaluator;

import dk.alexandra.fresco.framework.network.Network;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Default network for the evaluators, this interface bridges the raw network4
 * with the fresco default evaluators. This class makes the
 * communication on the network batched and hence throttled so evaluators behave nice
 * on the network.
 * <br>
 * It is important to call flush to empty all buffers after sending and before receiving data
 */
public class NetworkBatchDecorator implements Network {

    private int noOfParties;

    private final Network network;

    private Map<Integer, ByteArrayOutputStream> output;

    private Map<Integer, ByteArrayInputStream> input;

    public NetworkBatchDecorator(int noOfParties, Network network) {
        this.noOfParties = noOfParties;
        this.network = network;
        this.output = new HashMap<>();
        this.input = new HashMap<>();
    }

    @Override
    public byte[] receive(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNoOfParties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void send(int id, byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Flushes the internal buffers and sends the (remaining) pieces over the wire.
     */
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
