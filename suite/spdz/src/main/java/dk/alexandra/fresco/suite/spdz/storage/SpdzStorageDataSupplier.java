package dk.alexandra.fresco.suite.spdz.storage;

import dk.alexandra.fresco.framework.builder.numeric.field.BigIntegerFieldDefinition;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldDefinition;
import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.sce.resources.storage.StreamedStorage;
import dk.alexandra.fresco.framework.sce.resources.storage.exceptions.NoMoreElementsException;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzInputMask;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzSInt;
import dk.alexandra.fresco.suite.spdz.datatypes.SpdzTriple;
import java.math.BigInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Data supplier which supplies the SPDZ protocol suite with preprocessed data.
 * It fetches data from the native storage object within FRESCO and assumes that
 * something else put it there already. See e.g. @NewDataRetriever for a way to
 * do so.
 *
 * @author Kasper Damgaard
 */
public class SpdzStorageDataSupplier implements SpdzDataSupplier {

    private static final Logger logger = LoggerFactory.getLogger(SpdzStorageDataSupplier.class);

    public static final String STORAGE_FOLDER = "spdz/";

    public static final String SSK_KEY = "SSK";

    public static final String MODULUS_KEY = "MOD_P";

    public static final String TRIPLE_KEY_PREFIX = "TRIPLE_";

    public static final String EXP_PIPE_KEY_PREFIX = "EXP_PIPE_";

    public static final String SQUARE_KEY_PREFIX = "SQUARE_";

    public static final String BIT_KEY_PREFIX = "BIT_";

    public static final String INPUT_KEY_PREFIX = "INPUT_";

    public static final String STORAGE_NAME_PREFIX = STORAGE_FOLDER + "SPDZ_";

    public static final String GLOBAL_STORAGE = "GLOBAL";

    public static final String INPUT_STORAGE = "INPUT_";

    public static final String EXP_PIPE_STORAGE = "EXP";

    public static final String TRIPLE_STORAGE = "TRIPLE";

    public static final String BIT_STORAGE = "BIT";

    private StreamedStorage storage;

    private String storageName;

    private int tripleCounter = 0;

    private int expPipeCounter = 0;

    private int[] inputMaskCounters;

    private int bitCounter = 0;

    private FieldElement ssk;

    private FieldDefinition definition;

    /**
     * Creates a new supplier which takes preprocessed data from the native
     * storage object of FRESCO.
     *
     * @param storage The FRESCO native storage object
     * @param storageName The name of the 'database' we should use (e.g. the full filename).
     * @param noOfParties The number of parties in the computation.
     */
    public SpdzStorageDataSupplier(StreamedStorage storage, String storageName, int noOfParties) {
        this.storage = storage;
        this.storageName = storageName;
        this.inputMaskCounters = new int[noOfParties];
    }

    @Override
    public SpdzTriple getNextTriple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzSInt[] getNextExpPipe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpdzInputMask getNextInputMask(int towardPlayerId) {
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

    @Override
    public SpdzSInt getNextRandomFieldElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
