package dk.alexandra.fresco.lib.generic;

import dk.alexandra.fresco.framework.NativeProtocol;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import java.util.Collections;
import java.util.List;

/**
 * Generic native protocol implementing validation of previously received broadcast. <p>Used as a
 * building block in {@link BroadcastComputation}.</p>
 */
public class BroadcastValidationProtocol<ResourcePoolT extends ResourcePool> implements NativeProtocol<Void, ResourcePoolT> {

    private final List<byte[]> input;

    private SecureBroadcastUtil broadcast;

    private byte[] digest;

    /**
     * Creates new {@link BroadcastValidationProtocol}.
     *
     * @param input inputs received that need to be validated.
     */
    public BroadcastValidationProtocol(List<byte[]> input) {
        this.input = input;
    }

    public BroadcastValidationProtocol(byte[] input) {
        this(Collections.singletonList(input));
    }

    @Override
    public Void out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvaluationStatus evaluate(int round, ResourcePoolT resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
