package dk.alexandra.fresco.suite.spdz2k.protocols.natives;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import dk.alexandra.fresco.framework.util.OpenedValueStore;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kSInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.UInt;
import dk.alexandra.fresco.suite.spdz2k.resource.Spdz2kResourcePool;
import java.math.BigInteger;
import java.util.List;

/**
 * Native protocol for opening a secret value to all parties.
 */
public class Spdz2kOutputToAllProtocol<PlainT extends CompUInt<?, ?, PlainT>> extends Spdz2kNativeProtocol<BigInteger, PlainT> implements RequiresMacCheck {

    private final DRes<SInt> share;

    private BigInteger opened;

    private Spdz2kSInt<PlainT> authenticatedElement;

    /**
     * Creates new {@link Spdz2kOutputToAllProtocol}.
     *
     * @param share value to open
     */
    public Spdz2kOutputToAllProtocol(DRes<SInt> share) {
        this.share = share;
    }

    @Override
    public EvaluationStatus evaluate(int round, Spdz2kResourcePool<PlainT> resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
