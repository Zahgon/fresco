package dk.alexandra.fresco.suite.spdz;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.PreprocessedValues;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.field.integer.BasicNumericContext;
import dk.alexandra.fresco.suite.spdz.gates.SpdzAddProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzAddProtocolKnownLeft;
import dk.alexandra.fresco.suite.spdz.gates.SpdzInputProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzKnownSIntProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzMultProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzMultProtocolKnownLeft;
import dk.alexandra.fresco.suite.spdz.gates.SpdzOutputSingleProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzOutputToAllProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzRandomProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzSubtractProtocol;
import dk.alexandra.fresco.suite.spdz.gates.SpdzSubtractProtocolKnownLeft;
import dk.alexandra.fresco.suite.spdz.gates.SpdzSubtractProtocolKnownRight;
import java.math.BigInteger;

/**
 * Basic native builder for the SPDZ protocol suite.
 */
public class SpdzBuilder implements BuilderFactoryNumeric {

    private BasicNumericContext basicNumericContext;

    SpdzBuilder(BasicNumericContext basicNumericContext) {
        this.basicNumericContext = basicNumericContext;
    }

    @Override
    public BasicNumericContext getBasicNumericContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PreprocessedValues createPreprocessedValues(ProtocolBuilderNumeric protocolBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Numeric createNumeric(ProtocolBuilderNumeric protocolBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
