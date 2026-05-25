package dk.alexandra.fresco.framework.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Implements {@link OpenedValueStore}.
 */
public class OpenedValueStoreImpl<AuthT, OpenT> implements OpenedValueStore<AuthT, OpenT> {

    private List<AuthT> sharesWithMacs;

    private List<OpenT> openValues;

    public OpenedValueStoreImpl() {
        this.sharesWithMacs = new ArrayList<>();
        this.openValues = new ArrayList<>();
    }

    @Override
    public void pushOpenedValues(List<AuthT> newSharesWithMacs, List<OpenT> newOpenedValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pushOpenedValue(AuthT newShareWithMac, OpenT newOpenedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Pair<List<AuthT>, List<OpenT>> popValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasPendingValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean exceedsThreshold(int threshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
