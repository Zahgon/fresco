package dk.alexandra.fresco.tools.bitTriples;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.tools.bitTriples.cointossing.CoinTossingMpc;
import dk.alexandra.fresco.tools.bitTriples.elements.MultiplicationTriple;
import dk.alexandra.fresco.tools.bitTriples.prg.BytePrg;
import dk.alexandra.fresco.tools.bitTriples.prg.BytePrgImpl;
import dk.alexandra.fresco.tools.bitTriples.triple.TripleGeneration;
import java.util.List;

/**
 * Implementation of the main MASCOT protocol (<a href="https://eprint.iacr.org/2016/505.pdf">https://eprint.iacr.org/2016/505.pdf</a>)
 * which can be used for the SPDZ pre-processing phase. <br> Supports generation of multiplication
 * triples, random authenticated elements, and random authenticated bits.
 */
public class BitTriple {

    private final TripleGeneration tripleGeneration;

    //private final BitConverter bitConverter;
    private final BitTripleResourcePool resourcePool;

    /**
     * Creates new {@link BitTriple}.
     */
    public BitTriple(BitTripleResourcePool resourcePool, Network network, StrictBitVector macKeyShareLeft, StrictBitVector macKeyShareRight) {
        this.resourcePool = resourcePool;
        // agree on joint seed
        StrictBitVector jointSeed = new CoinTossingMpc(resourcePool, network).generateJointSeed(resourcePool.getPrgSeedBitLength());
        BytePrg jointSampler = new BytePrgImpl(jointSeed);
        this.tripleGeneration = new TripleGeneration(resourcePool, network, resourcePool.getComputationalSecurityBitParameter(), jointSampler, macKeyShareLeft, macKeyShareRight);
    }

    /**
     * Generates a batch of multiplication triples.
     *
     * It only possible to generate a set number of triples, dependant on the statistical security parameter(SSP):
     *  SSP | Number of triples
     *  40  | 163 | 2047 | 16389 | 223016 | 1864191
     *  60  | 63  | 511  | 7281  | 83885  | 671088 | 5368708
     *
     * @param numTriples number of triples in batch
     * @return multiplication triples
     */
    public List<MultiplicationTriple> getTriples(int numTriples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static int triplesToCreate(int atLeast, int securityParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
