package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.SpdzResourcePool;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import java.math.BigInteger;

public class SpdzSubtractProtocolKnownRight extends SpdzNativeProtocol<SInt> {

    private final DRes<SInt> left;

    private final BigInteger right;

    private SpdzSInt out;

    public SpdzSubtractProtocolKnownRight(DRes<SInt> left, BigInteger right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public SpdzSInt out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvaluationStatus evaluate(int round, SpdzResourcePool spdzResourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
