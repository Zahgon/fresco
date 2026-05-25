package dk.alexandra.fresco.lib.common.math.integer.binary;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.compare.lt.LessThanZero;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelectRow;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * If n is the bitlength of the input and l is an upper bound for the bit length, this protocol
 * computes <i>c = 2<sup>l-n</sup></i> and returns the pair <i>(c, l-n)</i>. The input has to be
 * non-zero. If the bit length of the input is larger than l, the computation returns (1, 0).
 */
public class NormalizeSInt implements Computation<Pair<DRes<SInt>, DRes<SInt>>, ProtocolBuilderNumeric> {

    private final DRes<SInt> input;

    private final int l;

    public NormalizeSInt(DRes<SInt> input, int l) {
        this.input = input;
        this.l = l;
    }

    @Override
    public DRes<Pair<DRes<SInt>, DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class InternalNorm implements Computation<List<DRes<SInt>>, ProtocolBuilderNumeric> {

        private final List<SInt> bits;

        private final DRes<SInt> b;

        private final DRes<SInt> s;

        private InternalNorm(List<SInt> bits, DRes<SInt> signBit, DRes<SInt> sign) {
            this.bits = bits;
            this.b = signBit;
            this.s = sign;
        }

        @Override
        public DRes<List<DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
