package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.SpdzResourcePool;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import java.math.BigInteger;
import java.util.List;

public class SpdzOutputToAllProtocol extends SpdzNativeProtocol<BigInteger> implements SpdzOutputProtocol {

    private DRes<SInt> in;

    private BigInteger out;

    public SpdzOutputToAllProtocol(DRes<SInt> in) {
        this.in = in;
    }

    @Override
    public EvaluationStatus evaluate(int round, SpdzResourcePool spdzResourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
