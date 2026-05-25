package dk.alexandra.fresco.framework.sce.resources.storage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class InMemoryStorage implements Storage {

    private Map<String, Map<String, Serializable>> objects;

    public InMemoryStorage() {
        this.objects = new HashMap<>();
    }

    @Override
    public boolean putObject(String name, String key, Serializable o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends Serializable> T getObject(String name, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
