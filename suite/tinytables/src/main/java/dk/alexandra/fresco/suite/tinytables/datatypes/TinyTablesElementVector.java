package dk.alexandra.fresco.suite.tinytables.datatypes;

import dk.alexandra.fresco.framework.util.RegularBitVector;
import java.io.Serializable;

/**
 * This class implements a storage optimised way of keeping TinyTablesElements. Here each is
 * represented only by it's share in a {@link RegularBitVector}. So if using {@link #setShare},
 * {@link #get} on the same index will not return the same TinyTablesElement but simply a
 * TinyTablesElement with the same share.
 */
public class TinyTablesElementVector implements Serializable {

    /**
     */
    private static final long serialVersionUID = 7821130884908398461L;

    private final RegularBitVector values;

    public TinyTablesElementVector(byte[] shares, int size) {
        this.values = new RegularBitVector(shares, size);
    }

    public TinyTablesElementVector(int size) {
        this.values = new RegularBitVector(size);
    }

    public void setShare(int index, boolean share) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TinyTablesElement get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] payload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RegularBitVector open(TinyTablesElementVector... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
