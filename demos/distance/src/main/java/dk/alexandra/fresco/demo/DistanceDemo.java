package dk.alexandra.fresco.demo;

import dk.alexandra.fresco.demo.cli.CmdLineUtil;
import dk.alexandra.fresco.framework.Application;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.configuration.NetworkConfiguration;
import dk.alexandra.fresco.framework.sce.SecureComputationEngine;
import dk.alexandra.fresco.framework.sce.resources.ResourcePool;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.value.SInt;
import java.io.IOException;
import java.math.BigInteger;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.Option;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A simple demo computing the distance between two secret points.
 */
public class DistanceDemo implements Application<BigInteger, ProtocolBuilderNumeric> {

    private static Logger log = LoggerFactory.getLogger(DistanceDemo.class);

    private int myId;

    private int myX;

    private int myY;

    /**
     * Construct a new DistanceDemo.
     * @param id The party id
     * @param x The x coordinate
     * @param y The y coordinate
     */
    public DistanceDemo(int id, int x, int y) {
        this.myId = id;
        this.myX = x;
        this.myY = y;
    }

    @Override
    public DRes<BigInteger> buildComputation(ProtocolBuilderNumeric producer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Main method for DistanceDemo.
     * @param args Arguments for the application
     * @throws IOException In case of network problems
     */
    public static <ResourcePoolT extends ResourcePool> void main(String[] args) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
