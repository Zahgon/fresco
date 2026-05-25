package dk.alexandra.fresco.lib.common.math.integer.linalg;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/**
 * Computes the inner product - i.e. <code>Sum(a[0]*b[1], ..., a[n]*b[n])</code> by first computing
 * all the multiplications in parallel, then summing up.
 */
public class InnerProduct implements Computation<SInt, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> vectorA;

    private final List<DRes<SInt>> vectorB;

    public InnerProduct(List<DRes<SInt>> vectorA, List<DRes<SInt>> vectorB) {
        this.vectorA = getRandomAccessList(vectorA);
        this.vectorB = getRandomAccessList(vectorB);
    }

    private List<DRes<SInt>> getRandomAccessList(List<DRes<SInt>> vectorA) {
        if (vectorA instanceof RandomAccess) {
            return vectorA;
        } else {
            return new ArrayList<>(vectorA);
        }
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
