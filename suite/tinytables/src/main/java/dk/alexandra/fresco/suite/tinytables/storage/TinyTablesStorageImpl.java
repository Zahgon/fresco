package dk.alexandra.fresco.suite.tinytables.storage;

import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTable;
import dk.alexandra.fresco.suite.tinytables.datatypes.TinyTablesElement;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TinyTablesStorageImpl implements TinyTablesStorage {

    /**
     */
    private static final long serialVersionUID = -1135044173153933992L;

    private Map<Integer, TinyTable> tinyTables = new ConcurrentHashMap<>();

    private Map<Integer, TinyTablesElement> maskShares = new ConcurrentHashMap<>();

    @Override
    public TinyTable getTinyTable(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void storeTinyTable(int id, TinyTable table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void storeMaskShare(int id, TinyTablesElement r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TinyTablesElement getMaskShare(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
