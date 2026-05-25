package dk.alexandra.fresco.lib.common.collections.io;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.ComputationParallel;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;

/**
 * Implements a open operation on a pair of {@code DRes<SInt>}.
 */
public class OpenPair implements ComputationParallel<Pair<DRes<BigInteger>, DRes<BigInteger>>, ProtocolBuilderNumeric> {

    private final DRes<Pair<DRes<SInt>, DRes<SInt>>> closedPair;

    /**
     * Makes a new OpenPair
     *
     * @param closedPair the pair to open.
     */
    public OpenPair(DRes<Pair<DRes<SInt>, DRes<SInt>>> closedPair) {
        super();
        this.closedPair = closedPair;
    }

    @Override
    public DRes<Pair<DRes<BigInteger>, DRes<BigInteger>>> buildComputation(ProtocolBuilderNumeric par) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
