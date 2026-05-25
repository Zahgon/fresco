package dk.alexandra.fresco.lib.lp;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.lib.common.math.integer.conditional.ConditionalSelect;
import dk.alexandra.fresco.lib.common.math.DefaultAdvancedNumeric;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class UpdateMatrix implements Computation<Matrix<DRes<SInt>>, ProtocolBuilderNumeric> {

    private Matrix<DRes<SInt>> oldUpdateMatrix;

    private List<DRes<SInt>> L;

    private List<DRes<SInt>> C;

    private DRes<SInt> p, p_prime;

    UpdateMatrix(Matrix<DRes<SInt>> oldUpdateMatrix, List<DRes<SInt>> L, List<DRes<SInt>> C, DRes<SInt> p, DRes<SInt> p_prime) {
        this.oldUpdateMatrix = oldUpdateMatrix;
        this.L = L;
        this.C = C;
        this.p = p;
        this.p_prime = p_prime;
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
