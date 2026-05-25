package dk.alexandra.fresco.lib.common.math.integer.min;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelect;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Computes the minimum element in a list.
 */
public class Minimum implements Computation<Pair<List<DRes<SInt>>, SInt>, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> xs;

    private final int size;

    public Minimum(List<DRes<SInt>> xs) {
        this.size = xs.size();
        if (this.size < 2) {
            throw new IllegalArgumentException("Minimum protocol. Size should never be less than 2.");
        }
        this.xs = xs;
    }

    @Override
    public DRes<Pair<List<DRes<SInt>>, SInt>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
