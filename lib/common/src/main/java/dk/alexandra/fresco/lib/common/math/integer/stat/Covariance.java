package dk.alexandra.fresco.lib.common.math.integer.stat;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Computes the covariance over two data vectors. If the mean is known, a more precise result will
 * be given.
 */
public class Covariance implements Computation<SInt, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> data1;

    private final List<DRes<SInt>> data2;

    private final DRes<SInt> mean1;

    private final DRes<SInt> mean2;

    public Covariance(List<DRes<SInt>> data1, List<DRes<SInt>> data2, DRes<SInt> mean1, DRes<SInt> mean2) {
        this.data1 = data1;
        this.data2 = data2;
        if (data1.size() != data2.size()) {
            throw new IllegalArgumentException("Must have same sample size.");
        }
        this.mean1 = mean1;
        this.mean2 = mean2;
    }

    public Covariance(List<DRes<SInt>> data1, List<DRes<SInt>> data2) {
        this(data1, data2, null, null);
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
