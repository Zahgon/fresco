package dk.alexandra.fresco.demo;

import dk.alexandra.fresco.framework.Application;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;

/**
 * Tiny application for a two party case which computes the sum of the inputs, and outputs the
 * result.
 *
 * @author kasperdamgard
 */
public class SumAndOutputApplication implements Application<BigInteger, ProtocolBuilderNumeric> {

    private InputApplication inputApp;

    public SumAndOutputApplication(InputApplication inputApp) {
        this.inputApp = inputApp;
    }

    @Override
    public DRes<BigInteger> buildComputation(ProtocolBuilderNumeric producer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
