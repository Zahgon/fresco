package dk.alexandra.fresco.suite.spdz.gates;

import dk.alexandra.fresco.tools.commitment.CoinTossingComputation;
import dk.alexandra.fresco.tools.commitment.CommitmentComputation;
import dk.alexandra.fresco.tools.commitment.HashBasedCommitmentSerializer;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.MaliciousException;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.util.AesCtrDrbg;
import dk.alexandra.fresco.framework.util.Drbg;
import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import java.math.BigInteger;
import java.util.List;
import java.util.function.Function;

/**
 * Protocol which handles the MAC check internal to SPDZ. If this protocol reaches the end, no
 * malicious activity was detected and the storage is reset.
 */
public class SpdzMacCheckProtocol implements Computation<Void, ProtocolBuilderNumeric> {

    private final BigInteger modulus;

    private final List<SpdzSInt> closedValues;

    private final List<FieldElement> openedValues;

    private final FieldElement alpha;

    private final Function<byte[], Drbg> jointDrbgSupplier;

    private final int drbgByteLength;

    /**
     * Protocol which handles the MAC check internal to SPDZ. If this protocol reaches the end, no
     * malicious activity was detected and the storage is reset.
     *
     * @param toCheck opened values and corresponding macs to check
     * @param modulus the global modulus used
     * @param jointDrbgSupplier supplier of DRBG to be used for joint randomness
     * @param alpha this party's key share
     * @param drbgSeedBitLength seed length for local DRBG
     */
    public SpdzMacCheckProtocol(final Pair<List<SpdzSInt>, List<FieldElement>> toCheck, final BigInteger modulus, final Function<byte[], Drbg> jointDrbgSupplier, final FieldElement alpha, final int drbgSeedBitLength) {
        this.closedValues = toCheck.getFirst();
        this.openedValues = toCheck.getSecond();
        this.modulus = modulus;
        this.jointDrbgSupplier = jointDrbgSupplier;
        this.alpha = alpha;
        this.drbgByteLength = drbgSeedBitLength / 8;
    }

    @Override
    public DRes<Void> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FieldElement[] sampleRandomCoefficients(int numCoefficients, FieldDefinition fieldDefinition, Drbg jointDrbg) {
        FieldElement[] coefficients = new FieldElement[numCoefficients];
        for (int i = 0; i < numCoefficients; i++) {
            byte[] bytes = new byte[modulus.bitLength() / Byte.SIZE];
            jointDrbg.nextBytes(bytes);
            coefficients[i] = fieldDefinition.createElement(new BigInteger(bytes));
        }
        return coefficients;
    }
}
