package dk.alexandra.fresco.suite.dummy.arithmetic;

import dk.alexandra.fresco.framework.ProtocolCollection;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.lib.field.integer.BasicNumericContext;
import dk.alexandra.fresco.suite.ProtocolSuite;
import dk.alexandra.fresco.suite.ProtocolSuiteNumeric;

/**
 * The {@link ProtocolSuite} of the Dummy Arithmetic suite. Uses a
 * {@link DummyArithmeticResourcePool} and provides a {@link ProtocolBuilderNumeric}. <b>NB: Do NOT
 * use in production!</b>
 */
public class DummyArithmeticProtocolSuite implements ProtocolSuiteNumeric<DummyArithmeticResourcePool> {

    private final FieldDefinition fieldDefinition;

    private final int maxBitLength;

    private final int precision;

    public DummyArithmeticProtocolSuite(FieldDefinition fieldDefinition, int maxBitLength, int precision) {
        this.fieldDefinition = fieldDefinition;
        this.maxBitLength = maxBitLength;
        this.precision = precision;
    }

    @Override
    public BuilderFactoryNumeric init(DummyArithmeticResourcePool resourcePool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RoundSynchronization<DummyArithmeticResourcePool> createRoundSynchronization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
