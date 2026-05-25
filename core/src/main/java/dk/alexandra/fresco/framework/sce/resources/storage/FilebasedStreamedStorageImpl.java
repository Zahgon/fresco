package dk.alexandra.fresco.framework.sce.resources.storage;

import dk.alexandra.fresco.framework.sce.resources.storage.exceptions.NoMoreElementsException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Streamed Storage based on files.
 */
public class FilebasedStreamedStorageImpl implements StreamedStorage {

    private Map<String, ObjectInputStream> oiss;

    private Map<String, ObjectOutputStream> ooss;

    private Storage storage;

    private static final Logger logger = LoggerFactory.getLogger(FilebasedStreamedStorageImpl.class);

    /**
     * Creates an instance of the file based streamed storage. For non-streamable object, the given
     * internal storage is used.
     *
     * @param internalStorage The storage used for non-streamable objects
     */
    public FilebasedStreamedStorageImpl(Storage internalStorage) {
        this(internalStorage, new HashMap<>(), new HashMap<>());
    }

    /**
     * Creates an instance of the file based streamed storage. For non-streamable object, the given
     * internal storage is used.
     *
     * @param internalStorage The storage used for non-streamable objects
     * @param inputs a map from store names to input streams reading from the named store
     * @param inputs a map from store names to output streams writing to the named store
     */
    protected FilebasedStreamedStorageImpl(Storage internalStorage, Map<String, ObjectInputStream> inputs, Map<String, ObjectOutputStream> outputs) {
        this.storage = internalStorage;
        oiss = inputs;
        ooss = outputs;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends Serializable> T getNext(String name) throws NoMoreElementsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean putNext(String name, Serializable o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean putObject(String name, String key, Serializable o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Serializable> T getObject(String name, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
