package dk.alexandra.fresco.suite.dummy.bool;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.binary.Binary;
import dk.alexandra.fresco.framework.builder.binary.BuilderFactoryBinary;
import dk.alexandra.fresco.framework.builder.binary.ProtocolBuilderBinary;
import dk.alexandra.fresco.framework.builder.numeric.BuilderFactoryNumeric;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import dk.alexandra.fresco.framework.value.SBool;
import java.util.Random;

/**
 * A {@link BuilderFactoryNumeric} implementation for the Dummy Boolean suite. This class has
 * built-in support for logging the amount of different operations (i.e. protocols) that the
 * application asks for.
 */
public class DummyBooleanBuilderFactory implements BuilderFactoryBinary {

    private final Random rand;

    public DummyBooleanBuilderFactory() {
        this.rand = new Random(0);
    }

    @Override
    public Binary createBinary(ProtocolBuilderBinary builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
