package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.suite.spdz.SpdzResourcePool;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzTriple;
import dk.alexandra.fresco.suite.spdz.storage.SpdzDataSupplier;

public class SpdzMultProtocol extends SpdzNativeProtocol<SInt> {

    private DRes<SInt> left;

    private DRes<SInt> right;

    private SpdzSInt out;

    private SpdzTriple triple;

    // my share of the differences [x]-[a]
    private SpdzSInt epsilon;

    // and [y]-[b].
    private SpdzSInt delta;

    public SpdzMultProtocol(DRes<SInt> left, DRes<SInt> right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public EvaluationStatus evaluate(int round, SpdzResourcePool spdzResourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzSInt out() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
