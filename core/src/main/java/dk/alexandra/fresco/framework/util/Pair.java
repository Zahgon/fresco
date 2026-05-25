package dk.alexandra.fresco.framework.util;

import dk.alexandra.fresco.framework.DRes;

public class Pair<S, T> {

    private final S first;

    private final T second;

    public Pair(S first, T second) {
        this.first = first;
        this.second = second;
    }

    public static <S, T> DRes<Pair<S, T>> lazy(S first, T second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public S getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
