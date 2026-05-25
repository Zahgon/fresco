package dk.alexandra.fresco.lib.common.compare.lt;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.logical.Logical;
import dk.alexandra.fresco.lib.common.util.SIntPair;
import java.util.ArrayList;
import java.util.List;

public class Carry implements Computation<List<SIntPair>, ProtocolBuilderNumeric> {

    private final List<SIntPair> pairs;

    Carry(List<SIntPair> pairs) {
        this.pairs = pairs;
    }

    @Override
    public DRes<List<SIntPair>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
