package dk.alexandra.fresco.suite.dummy.arithmetic;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.field.integer.BasicNumericContext;
import java.math.BigInteger;
import java.util.Random;

/**
 * A {@link BuilderFactoryNumeric} implementation for the Dummy Arithmetic suite. This class has
 * built-in support for logging the amount of different operations (i.e. protocols) that the
 * application asks for.
 */
public class DummyArithmeticBuilderFactory implements BuilderFactoryNumeric {

    private BasicNumericContext basicNumericContext;

    private Random rand;

    /**
     * Creates a dummy arithmetic builder factory which creates basic numeric operations.
     *
     * @param basicNumericContext The numeric context we work within.
     */
    public DummyArithmeticBuilderFactory(BasicNumericContext basicNumericContext) {
        super();
        this.basicNumericContext = basicNumericContext;
        this.rand = new Random(0);
    }

    @Override
    public BasicNumericContext getBasicNumericContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Numeric createNumeric(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
