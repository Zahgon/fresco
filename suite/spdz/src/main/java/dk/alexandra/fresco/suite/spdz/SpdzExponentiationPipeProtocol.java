package dk.alexandra.fresco.suite.spdz;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.gates.SpdzNativeProtocol;
import java.util.LinkedList;
import java.util.List;

public class SpdzExponentiationPipeProtocol extends SpdzNativeProtocol<List<DRes<SInt>>> {

    private List<DRes<SInt>> result;

    private int pipeLength;

    public SpdzExponentiationPipeProtocol(int pipeLength) {
        this.pipeLength = pipeLength;
    }

    @Override
    public EvaluationStatus evaluate(int round, SpdzResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<DRes<SInt>> out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
