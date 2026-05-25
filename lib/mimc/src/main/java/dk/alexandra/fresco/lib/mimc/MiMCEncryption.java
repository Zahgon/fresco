package dk.alexandra.fresco.lib.mimc;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/**
 * MiMC encryption is a symmetric cipher which can be used to great effect when utilizing it within
 * MPC. Implementation is done using <a href="https://eprint.iacr.org/2016/492.pdf">this paper</a>
 * as base line. Encryption is both simple and fast, but decryption is a heavy operation.
 */
public class MiMCEncryption implements Computation<SInt, ProtocolBuilderNumeric> {

    /**
     * Used as "required round" parameter when the default number of rounds should be used.
     */
    static final int USE_DEFAULT_ROUNDS = -1;

    // TODO: require that our modulus - 1 and 3 are co-prime
    private final DRes<SInt> encryptionKey;

    private final DRes<SInt> plainText;

    private final int requestedRounds;

    private final MiMCRoundConstantFactory roundConstants;

    private static final Map<BigInteger, Integer> rounds = new HashMap<>();

    private static final BigInteger THREE = BigInteger.valueOf(3);

    /**
     * Implementation of the MiMC decryption protocol.
     *
     * @param plainText The secret-shared plain text to encrypt.
     * @param encryptionKey The symmetric (secret-shared) key we will use to encrypt.
     * @param requiredRounds The number of rounds to use.
     */
    public MiMCEncryption(DRes<SInt> plainText, DRes<SInt> encryptionKey, int requiredRounds) {
        this(plainText, encryptionKey, requiredRounds, new MiMCConstants());
    }

    /**
     * Implementation of the MiMC decryption protocol.
     *
     * @param plainText The secret-shared plain text to encrypt.
     * @param encryptionKey The symmetric (secret-shared) key we will use to encrypt.
     * @param requiredRounds The number of rounds to use.
     * @param roundConstantFactory a factory to produce the round constants used in MiMC. Providing
     *     this may optimize the local computation involved in MiMC as we only need to sample the
     *     round constants once.
     */
    public MiMCEncryption(DRes<SInt> plainText, DRes<SInt> encryptionKey, int requiredRounds, MiMCRoundConstantFactory roundConstantFactory) {
        this.roundConstants = roundConstantFactory;
        this.encryptionKey = encryptionKey;
        this.plainText = plainText;
        this.requestedRounds = requiredRounds;
    }

    /**
     * Implementation of the MiMC decryption protocol. Using default amount of rounds, log_3(modulus)
     * rounded up.
     *
     * @param plainText The secret-shared plain text to encrypt.
     * @param encryptionKey The symmetric (secret-shared) key we will use to encrypt.
     */
    public MiMCEncryption(DRes<SInt> plainText, DRes<SInt> encryptionKey) {
        this(plainText, encryptionKey, USE_DEFAULT_ROUNDS);
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int getRequiredRounds(BigInteger modulus, int requestedRounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
