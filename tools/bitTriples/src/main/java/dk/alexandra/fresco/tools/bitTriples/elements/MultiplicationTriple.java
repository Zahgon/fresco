package dk.alexandra.fresco.tools.bitTriples.elements;

import dk.alexandra.fresco.framework.builder.numeric.Addable;

/**
 * A secret-shared authenticated multiplication triple. <p>Holds three elements [a],[b],[c] such
 * that [a * b] = [c]</p>
 */
public class MultiplicationTriple implements Addable<MultiplicationTriple> {

    private final AuthenticatedElement left;

    private final AuthenticatedElement right;

    private final AuthenticatedElement product;

    /**
     * Creates new multiplication triple.
     *
     * @param left left factor
     * @param right right factor
     * @param product product
     */
    public MultiplicationTriple(AuthenticatedElement left, AuthenticatedElement right, AuthenticatedElement product) {
        super();
        this.left = left;
        this.right = right;
        this.product = product;
    }

    public AuthenticatedElement getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AuthenticatedElement getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AuthenticatedElement getProduct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MultiplicationTriple add(MultiplicationTriple other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
