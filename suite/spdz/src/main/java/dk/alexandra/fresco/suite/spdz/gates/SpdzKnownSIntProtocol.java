package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.SpdzResourcePool;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import java.math.BigInteger;

public class SpdzKnownSIntProtocol extends SpdzNativeProtocol<SInt> {

    private final BigInteger value;

    private SpdzSInt secretValue;

    /**
     * Creates a gate loading a given value into a given SInt.
     *
     * @param value the value
     */
    public SpdzKnownSIntProtocol(BigInteger value) {
        this.value = value;
    }

    @Override
    public SInt out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvaluationStatus evaluate(int round, SpdzResourcePool spdzResourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static SpdzSInt createKnownSpdzElement(SpdzResourcePool spdzResourcePool, BigInteger input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
