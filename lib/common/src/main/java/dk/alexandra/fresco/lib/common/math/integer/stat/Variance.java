package dk.alexandra.fresco.lib.common.math.integer.stat;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.util.ArrayList;
import java.util.List;

/**
 * Computes the varians from a list of SInt values and the previously
 * computed {@link Mean mean}.
 */
public class Variance implements Computation<SInt, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> data;

    private final DRes<SInt> mean;

    public Variance(List<DRes<SInt>> data, DRes<SInt> mean) {
        this.data = data;
        this.mean = mean;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
