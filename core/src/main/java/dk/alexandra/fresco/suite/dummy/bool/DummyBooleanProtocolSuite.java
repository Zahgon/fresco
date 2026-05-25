package dk.alexandra.fresco.suite.dummy.bool;

import dk.alexandra.fresco.framework.builder.binary.BuilderFactoryBinary;
import dk.alexandra.fresco.framework.sce.resources.ResourcePoolImpl;
import dk.alexandra.fresco.suite.ProtocolSuiteBinary;

/**
 * Dummy protocol suite that does no secret computation. Only for testing purposes.
 *
 * <b>NB: Do NOT use in production!</b>
 */
public class DummyBooleanProtocolSuite implements ProtocolSuiteBinary<ResourcePoolImpl> {

    @Override
    public RoundSynchronization<ResourcePoolImpl> createRoundSynchronization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BuilderFactoryBinary init(ResourcePoolImpl resourcePool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
