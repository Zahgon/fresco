package dk.alexandra.fresco.framework.builder.numeric;

import dk.alexandra.fresco.framework.util.TransposeUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * An implementing class must support arithmetic addition with instances of type {@link T}.
 */
public interface Addable<T> {

    T add(T other);

    /**
     * Computes sum of values in stream.
     */
    static <A extends Addable<A>> A sum(Stream<A> summands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes sum of values in list.
     */
    static <A extends Addable<A>> A sum(List<A> summands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds up elements in each column.
     *
     * @param rows rows to be added up
     * @return sum of rows
     */
    static <A extends Addable<A>> List<A> sumRows(List<List<A>> rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
