package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.SpdzResourcePool;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;

public class SpdzSubtractProtocol extends SpdzNativeProtocol<SInt> {

    private DRes<SInt> left;

    private DRes<SInt> right;

    private SpdzSInt out;

    public SpdzSubtractProtocol(DRes<SInt> left, DRes<SInt> right) {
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
