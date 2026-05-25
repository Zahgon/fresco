package dk.alexandra.fresco.demo;

import dk.alexandra.fresco.demo.cli.CmdLineUtil;
import dk.alexandra.fresco.framework.Application;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.SecureComputationEngine;
import dk.alexandra.fresco.framework.sce.SecureComputationEngineImpl;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Collections;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.mimc.MiMCAggregation;
import dk.alexandra.fresco.lib.common.collections.MatrixUtils;
import dk.alexandra.fresco.suite.ProtocolSuite;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AggregationDemo<ResourcePoolT extends ResourcePool> {

    /**
     * Generates mock input data.
     *
     * @return mock input matrix
     */
    public Matrix<BigInteger> readInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param result Prints result values to console.
     */
    public void writeOutputs(Matrix<BigInteger> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Executes application.
     *
     * @param sce the execution environment
     * @param rp resource pool
     */
    public void runApplication(SecureComputationEngine<ResourcePoolT, ProtocolBuilderNumeric> sce, ResourcePoolT rp, Network network) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Main.
     *
     * @param args must include player ID
     * @throws IOException In case of network failure.
     */
    public static <ResourcePoolT extends ResourcePool> void main(String[] args) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
