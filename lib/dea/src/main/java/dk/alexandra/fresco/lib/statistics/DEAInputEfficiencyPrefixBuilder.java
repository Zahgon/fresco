package dk.alexandra.fresco.lib.statistics;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.lp.LPTableau;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A builder to set up the LP-Prefix for a DEA input efficiency analysis.
 *
 * <p>
 * The initial LP tableau is set up using the Big-M method to handle the equality and greater-than
 * constraints. To handle the fact that this is minimization problem and our Simplex solver only
 * maximizes we simply negate the objective function. This, however, means that we must negate the
 * result of the Simplex solver in order to get the correct result.
 * </p>
 */
public class DEAInputEfficiencyPrefixBuilder implements Computation<SimpleLPPrefix, ProtocolBuilderNumeric> {

    private final List<List<DRes<SInt>>> basisInputs;

    private final List<List<DRes<SInt>>> basisOutputs;

    private final List<DRes<SInt>> targetInputs;

    private final List<DRes<SInt>> targetOutputs;

    public DEAInputEfficiencyPrefixBuilder(List<List<DRes<SInt>>> basisInputs, List<List<DRes<SInt>>> basisOutputs, List<DRes<SInt>> targetInputs, List<DRes<SInt>> targetOutputs) {
        this.basisInputs = basisInputs;
        this.basisOutputs = basisOutputs;
        this.targetInputs = targetInputs;
        this.targetOutputs = targetOutputs;
    }

    @Override
    public DRes<SimpleLPPrefix> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
