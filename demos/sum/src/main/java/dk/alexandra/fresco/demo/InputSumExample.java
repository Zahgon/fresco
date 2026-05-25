package dk.alexandra.fresco.demo;

import dk.alexandra.fresco.demo.cli.CmdLineUtil;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.SecureComputationEngine;
import dk.alexandra.fresco.framework.sce.SecureComputationEngineImpl;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import dk.alexandra.fresco.suite.ProtocolSuite;
import java.io.IOException;
import java.math.BigInteger;

public class InputSumExample {

    public InputSumExample() {
    }

    /**
     * Run the InputSumExample application.
     * @param sce The SCE to use
     * @param resourcePool The ResourcePool to use
     * @param network The network to use
     */
    public <ResourcePoolT extends ResourcePool> void runApplication(SecureComputationEngine<ResourcePoolT, ProtocolBuilderNumeric> sce, ResourcePoolT resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Main method for InputSumExample.
     * @param args arguments for the demo
     * @throws IOException if the network fails
     */
    public static <ResourcePoolT extends ResourcePool> void main(String[] args) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
