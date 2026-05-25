package dk.alexandra.fresco.suite.spdz;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.gates.SpdzNativeProtocol;

public class SpdzRandomBitProtocol extends SpdzNativeProtocol<SInt> {

    private SInt out;

    @Override
    public EvaluationStatus evaluate(int round, SpdzResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SInt out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
