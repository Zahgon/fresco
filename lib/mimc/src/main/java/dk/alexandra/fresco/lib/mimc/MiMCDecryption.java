package dk.alexandra.fresco.lib.mimc;

import static dk.alexandra.fresco.lib.mimc.MiMCEncryption.USE_DEFAULT_ROUNDS;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/**
 * MPC Decryption of an already MIMC encrypted number. See {@link MiMCEncryption} for more
 * information.
 */
public class MiMCDecryption implements Computation<SInt, ProtocolBuilderNumeric> {

    // TODO: require that our modulus - 1 and 3 are co-prime
    private final DRes<SInt> encryptionKey;

    private final DRes<SInt> cipherText;

    private final int requestedRounds;

    private final MiMCRoundConstantFactory roundConstants;

    private static final BigInteger THREE = BigInteger.valueOf(3);

    private static final Map<BigInteger, BigInteger> threeInverse = new HashMap<>();

    /**
     * Implementation of the MiMC decryption protocol.
     *
     * @param cipherText The secret-shared cipher text to decrypt.
     * @param encryptionKey The symmetric (secret-shared) key we will use to decrypt.
     * @param requiredRounds The number of rounds to use.
     * @param roundConstantFactory a factory to produce the round constants used in MiMC. Providing
     *     this may optimize the local computation involved in MiMC as we only need to sample the
     *     round constants once.
     */
    public MiMCDecryption(DRes<SInt> cipherText, DRes<SInt> encryptionKey, int requiredRounds, MiMCRoundConstantFactory roundConstantFactory) {
        this.roundConstants = roundConstantFactory;
        this.cipherText = cipherText;
        this.encryptionKey = encryptionKey;
        this.requestedRounds = requiredRounds;
    }

    /**
     * Implementation of the MiMC decryption protocol.
     *
     * @param cipherText The secret-shared cipher text to decrypt.
     * @param encryptionKey The symmetric (secret-shared) key we will use to decrypt.
     * @param requiredRounds The number of rounds to use.
     */
    public MiMCDecryption(DRes<SInt> cipherText, DRes<SInt> encryptionKey, int requiredRounds) {
        this(cipherText, encryptionKey, requiredRounds, new MiMCConstants());
    }

    /**
     * Implementation of the MiMC decryption protocol. Using default amount of rounds, log_3(modulus)
     * rounded up.
     *
     * @param cipherText The secret-shared cipher text to decrypt.
     * @param encryptionKey The symmetric (secret-shared) key we will use to decrypt.
     */
    public MiMCDecryption(DRes<SInt> cipherText, DRes<SInt> encryptionKey) {
        this(cipherText, encryptionKey, USE_DEFAULT_ROUNDS);
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BigInteger getThreeInverse(BigInteger modulus) {
        if (!threeInverse.containsKey(modulus)) {
            BigInteger expP = modulus.subtract(BigInteger.ONE);
            threeInverse.put(modulus, THREE.modInverse(expP));
        }
        return threeInverse.get(modulus);
    }

    private static final class IterationState implements DRes<IterationState> {

        private final int round;

        private final DRes<SInt> value;

        private IterationState(int round, DRes<SInt> value) {
            this.round = round;
            this.value = value;
        }

        @Override
        public IterationState out() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
