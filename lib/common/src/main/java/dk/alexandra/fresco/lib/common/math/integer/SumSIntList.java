package dk.alexandra.fresco.lib.common.math.integer;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Builder for a {@link Computation}s that sum lists of {@link SInt} secret-shared values.
 *
 * <p>Empty lists are allowed, and will always produce a value of {@code 0}.
 */
public class SumSIntList implements Computation<SInt, ProtocolBuilderNumeric> {

    private final List<DRes<SInt>> input;

    /**
     * Creates a new {@link SumSIntList}.
     *
     * @param list the list to sum. Not nullable.
     */
    public SumSIntList(List<DRes<SInt>> list) {
        input = Objects.requireNonNull(list);
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric iterationBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
