package dk.alexandra.fresco.suite.spdz.storage;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.Drbg;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.framework.util.ValidationUtils;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzInputMask;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzTriple;
import dk.alexandra.fresco.suite.spdz.preprocessing.MascotFormatConverter;
import dk.alexandra.fresco.tools.mascot.Mascot;
import dk.alexandra.fresco.tools.mascot.MascotResourcePoolImpl;
import dk.alexandra.fresco.tools.mascot.MascotSecurityParameters;
import dk.alexandra.fresco.tools.mascot.field.AuthenticatedElement;
import dk.alexandra.fresco.tools.mascot.field.InputMask;
import dk.alexandra.fresco.tools.mascot.field.MultiplicationTriple;
import dk.alexandra.fresco.tools.mascot.prg.FieldElementPrg;
import dk.alexandra.fresco.tools.mascot.prg.FieldElementPrgImpl;
import dk.alexandra.fresco.tools.ot.otextension.RotList;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A data supplier based on the Mascot protocol. Uses concrete implementation {@link Mascot}.
 */
public class SpdzMascotDataSupplier implements SpdzDataSupplier {

    private static final Logger logger = LoggerFactory.getLogger(SpdzMascotDataSupplier.class);

    private final int myId;

    private final int instanceId;

    private final int numberOfPlayers;

    private final Supplier<Network> tripleNetwork;

    private final FieldDefinition fieldDefinition;

    private final Function<Integer, SpdzSInt[]> preprocessedValues;

    private final FieldElement ssk;

    private final ArrayDeque<MultiplicationTriple> triples;

    private final Map<Integer, ArrayDeque<InputMask>> masks;

    private final ArrayDeque<AuthenticatedElement> randomElements;

    private final ArrayDeque<AuthenticatedElement> randomBits;

    private final int prgSeedLength;

    private final int modBitLength;

    private final int batchSize;

    private final Drbg drbg;

    private final Map<Integer, RotList> seedOts;

    private Mascot mascot;

    /**
     * Creates {@link SpdzMascotDataSupplier}.
     *
     * @param myId this party's id
     * @param numberOfPlayers number of players
     * @param instanceId identifier used to distinguish parallel instances of Mascot
     * @param tripleNetwork network supplier for network to be used by Mascot instance
     * @param fieldDefinition field definition
     * @param modBitLength bit length of modulus
     * @param preprocessedValues callback to generate exponentiation pipes. Nullable.
     * @param prgSeedLength bit length of prg
     * @param batchSize batch size in which Mascot will generate pre-processed material
     * @param ssk mac key share
     * @param seedOts pre-computed base OTs
     * @param drbg source of randomness
     */
    public SpdzMascotDataSupplier(int myId, int numberOfPlayers, int instanceId, Supplier<Network> tripleNetwork, FieldDefinition fieldDefinition, int modBitLength, Function<Integer, SpdzSInt[]> preprocessedValues, int prgSeedLength, int batchSize, FieldElement ssk, Map<Integer, RotList> seedOts, Drbg drbg) {
        ValidationUtils.assertValidId(myId, numberOfPlayers);
        this.myId = myId;
        this.numberOfPlayers = numberOfPlayers;
        this.instanceId = instanceId;
        this.tripleNetwork = Objects.requireNonNull(tripleNetwork);
        this.fieldDefinition = Objects.requireNonNull(fieldDefinition);
        // Allow null.
        this.preprocessedValues = preprocessedValues;
        this.triples = new ArrayDeque<>();
        this.masks = new HashMap<>();
        for (int partyId = 1; partyId <= numberOfPlayers; partyId++) {
            masks.put(partyId, new ArrayDeque<>());
        }
        this.randomElements = new ArrayDeque<>();
        this.randomBits = new ArrayDeque<>();
        this.prgSeedLength = prgSeedLength;
        this.modBitLength = modBitLength;
        this.batchSize = batchSize;
        this.ssk = Objects.requireNonNull(ssk);
        this.seedOts = Objects.requireNonNull(seedOts);
        this.drbg = Objects.requireNonNull(drbg);
    }

    /**
     * Creates instance of {@link SpdzMascotDataSupplier}.
     */
    public static SpdzMascotDataSupplier createSimpleSupplier(int myId, int numberOfPlayers, Supplier<Network> tripleNetwork, int modBitLength, FieldDefinition fieldDefinition, Function<Integer, SpdzSInt[]> preprocessedValues, Map<Integer, RotList> seedOts, Drbg drbg, FieldElement ssk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates random field element that can be used as the mac key share by the calling party.
     */
    public static FieldElement createRandomSsk(FieldDefinition definition, int prgSeedLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzTriple getNextTriple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzSInt getNextRandomFieldElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzSInt[] getNextExpPipe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzInputMask getNextInputMask(int towardsPlayerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzSInt getNextBit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldDefinition getFieldDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement getSecretSharedKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void ensureInitialized() {
        if (mascot != null) {
            return;
        }
        int numCandidatesPerTriple = 3;
        mascot = new Mascot(new MascotResourcePoolImpl(myId, numberOfPlayers, instanceId, drbg, seedOts, new MascotSecurityParameters(modBitLength, prgSeedLength, numCandidatesPerTriple), this.fieldDefinition), tripleNetwork.get(), ssk);
    }
}
