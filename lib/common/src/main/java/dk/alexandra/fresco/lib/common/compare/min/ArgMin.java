package dk.alexandra.fresco.lib.common.compare.min;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelect;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Computes the index of the minimum element in a list and the element itself. <p>The index is
 * expressed as a list of bits where all bits are 0 except for the bit at the index of the minimum
 * element, which is set to 1.</p>
 */
public class ArgMin implements Computation<Pair<List<DRes<SInt>>, SInt>, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> xs;

    private final int size;

    public ArgMin(List<DRes<SInt>> xs) {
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
