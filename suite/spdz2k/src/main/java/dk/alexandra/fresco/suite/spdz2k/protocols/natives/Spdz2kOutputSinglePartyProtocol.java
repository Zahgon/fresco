package dk.alexandra.fresco.suite.spdz2k.protocols.natives;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.OpenedValueStore;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.CompUInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kInputMask;
import dk.alexandra.fresco.suite.spdz2k.datatypes.Spdz2kSInt;
import dk.alexandra.fresco.suite.spdz2k.datatypes.UInt;
import dk.alexandra.fresco.suite.spdz2k.resource.Spdz2kResourcePool;
import dk.alexandra.fresco.suite.spdz2k.resource.storage.Spdz2kDataSupplier;
import java.math.BigInteger;
import java.util.List;

/**
 * Native protocol for opening a secret value to a single party.
 */
public class Spdz2kOutputSinglePartyProtocol<PlainT extends CompUInt<?, ?, PlainT>> extends Spdz2kNativeProtocol<BigInteger, PlainT> implements RequiresMacCheck {

    private final DRes<SInt> share;

    private final int outputParty;

    private BigInteger opened;

    private Spdz2kInputMask<PlainT> inputMask;

    private Spdz2kSInt<PlainT> inMinusMask;

    /**
     * Creates new {@link Spdz2kOutputSinglePartyProtocol}.
     *
     * @param share value to open
     * @param outputParty party to open to
     */
    public Spdz2kOutputSinglePartyProtocol(DRes<SInt> share, int outputParty) {
        this.share = share;
        this.outputParty = outputParty;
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
