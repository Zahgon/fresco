package dk.alexandra.fresco.lib.common.compare;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Computes the Hamming distance between an array of shared bits and a public value.
 */
public class HammingDistance implements Computation<SInt, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> bits;

    private final BigInteger publicValue;

    public HammingDistance(List<DRes<SInt>> bits, BigInteger publicValue) {
        this.bits = bits;
        this.publicValue = publicValue;
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
