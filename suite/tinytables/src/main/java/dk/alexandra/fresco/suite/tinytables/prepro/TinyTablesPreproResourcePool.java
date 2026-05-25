package dk.alexandra.fresco.suite.tinytables.prepro;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.sce.resources.ResourcePoolImpl;
import dk.alexandra.fresco.framework.util.*;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTable;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElementVector;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesTriple;
import dk.alexandra.fresco.suite.tinytables.ot.TinyTablesOt;
import dk.alexandra.fresco.suite.tinytables.prepro.protocols.TinyTablesPreproANDProtocol;
import dk.alexandra.fresco.suite.tinytables.prepro.protocols.TinyTablesPreproProtocol;
import dk.alexandra.fresco.suite.tinytables.storage.BatchTinyTablesTripleProvider;
import dk.alexandra.fresco.suite.tinytables.storage.TinyTablesStorage;
import dk.alexandra.fresco.suite.tinytables.storage.TinyTablesStorageImpl;
import dk.alexandra.fresco.suite.tinytables.storage.TinyTablesTripleProvider;
import dk.alexandra.fresco.suite.tinytables.util.TinyTablesTripleGenerator;
import dk.alexandra.fresco.suite.tinytables.util.Util;
import dk.alexandra.fresco.tools.cointossing.CoinTossing;
import dk.alexandra.fresco.tools.ot.otextension.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;

public class TinyTablesPreproResourcePool extends ResourcePoolImpl {

    private static final Logger LOGGER = LoggerFactory.getLogger(TinyTablesPreproResourcePool.class);

    private static final int TRIP_BATCH_SIZE = 8192;

    private final Drng drng;

    private final List<TinyTablesPreproANDProtocol> unprocessedAnds;

    private final TinyTablesStorage storage;

    private final File tinyTablesFile;

    private final Supplier<TinyTablesTripleProvider> supplier;

    private TinyTablesTripleProvider tinyTablesTripleProvider;

    /**
     * Creates an instance of the default implementation of a resource pool. This contains the basic
     * resources needed within FRESCO.
     *
     * @param myId The ID of the MPC party.
     * @param baseOt OT functionality for the base OTs
     * @param drbg Secure bit randomness generator
     * @param otBatchSize The amount of OTs to preprocess in a batch
     * @param tinyTablesFile file for data
     */
    public TinyTablesPreproResourcePool(int myId, TinyTablesOt baseOt, Drbg drbg, int computationalSecurity, int statisticalSecurity, int otBatchSize, File tinyTablesFile, Supplier<Network> network) {
        super(myId, 2);
        this.unprocessedAnds = Collections.synchronizedList(new ArrayList<>());
        this.storage = new TinyTablesStorageImpl();
        this.tinyTablesFile = tinyTablesFile;
        this.drng = new DrngImpl(drbg);
        this.supplier = () -> {
            RotList rotList = new RotList(drbg, computationalSecurity);
            CoinTossing ct = new CoinTossing(myId, Util.otherPlayerId(myId), drbg);
            OtExtensionResourcePool otExtRes = new BristolOtExtensionResourcePool(myId, Util.otherPlayerId(myId), computationalSecurity, statisticalSecurity, 1, drbg, ct, rotList);
            baseOt.init(network.get());
            int otherId = Util.otherPlayerId(getMyId());
            // Execute random seed OTs
            if (getMyId() < otherId) {
                rotList.send(baseOt);
                rotList.receive(baseOt);
            } else {
                rotList.receive(baseOt);
                rotList.send(baseOt);
            }
            ct.initialize(network.get());
            // Setup the OT extension
            RotFactory rotFactory = new RotFactory(otExtRes, network.get());
            BristolOtFactory otFactory = new BristolOtFactory(rotFactory, otExtRes, network.get(), otBatchSize);
            TinyTablesTripleGenerator generator = new TinyTablesTripleGenerator(getMyId(), getDrng(), otFactory);
            return new BatchTinyTablesTripleProvider(generator, TRIP_BATCH_SIZE);
        };
    }

    public Drng getDrng() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAndProtocol(TinyTablesPreproANDProtocol protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TinyTablesPreproANDProtocol> getUnprocessedAnds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void calculateTinyTables(Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeEvaluation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void storeTinyTables(TinyTablesStorage tinyTablesStorage, File file) throws IOException {
        file.createNewFile();
        try (FileOutputStream fout = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fout)) {
            oos.writeObject(tinyTablesStorage);
        }
    }

    public TinyTablesStorage getStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
