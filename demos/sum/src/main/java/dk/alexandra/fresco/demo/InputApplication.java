package dk.alexandra.fresco.demo;

import dk.alexandra.fresco.framework.Application;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Demo application. Takes a number of inputs and converts them to secret shared inputs by having
 * party 1 input them all.
 *
 * @author Kasper Damgaard
 */
public class InputApplication implements Application<List<SInt>, ProtocolBuilderNumeric> {

    private int[] inputs;

    private int length;

    public InputApplication(int[] inputs) {
        this.inputs = inputs;
        this.length = inputs.length;
    }

    public InputApplication(int length) {
        this.length = length;
    }

    @Override
    public DRes<List<SInt>> buildComputation(ProtocolBuilderNumeric producer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
