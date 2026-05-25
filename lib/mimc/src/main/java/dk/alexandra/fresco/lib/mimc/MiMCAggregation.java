package dk.alexandra.fresco.lib.mimc;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Collections;
import dk.alexandra.fresco.lib.common.collections.DefaultCollections;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class MiMCAggregation implements Computation<Matrix<DRes<SInt>>, ProtocolBuilderNumeric> {

    private final DRes<Matrix<DRes<SInt>>> values;

    private final int groupColIdx;

    private final int aggColIdx;

    /**
     * Performs a SQL-like group-by sum operation. Groups rows by column <code>groupColIdx</code> and
     * sums values in resulting groups in column <code>aggColIdx</code>. <br>
     * NOTE: this particular implementation leaks equality of values in column <code>groupColIdx
     * </code> and the size of the result.
     *
     * @param values rows to be aggregated
     * @param groupColIdx column to group by
     * @param aggColIdx column to aggregate
     */
    public MiMCAggregation(DRes<Matrix<DRes<SInt>>> values, int groupColIdx, int aggColIdx) {
        super();
        this.values = values;
        this.groupColIdx = groupColIdx;
        this.aggColIdx = aggColIdx;
    }

    private Matrix<DRes<SInt>> toMatrix(Map<BigInteger, DRes<SInt>> groupedByCipher, Map<BigInteger, DRes<SInt>> cipherToShare) {
        ArrayList<ArrayList<DRes<SInt>>> result = new ArrayList<>(groupedByCipher.size());
        for (Entry<BigInteger, DRes<SInt>> keyAndValues : groupedByCipher.entrySet()) {
            ArrayList<DRes<SInt>> row = new ArrayList<>(2);
            row.add(cipherToShare.get(keyAndValues.getKey()));
            row.add(keyAndValues.getValue());
            result.add(row);
        }
        return new Matrix<>(result.size(), 2, result);
    }

    @Override
    public DRes<Matrix<DRes<SInt>>> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class TripleWithCipher extends Triple<DRes<SInt>, DRes<SInt>, DRes<BigInteger>> {

        public TripleWithCipher(DRes<SInt> key, DRes<SInt> value, DRes<BigInteger> cipher) {
            super(key, value, cipher);
        }
    }

    private class Triple<K, V, C> {

        private final K key;

        private final V value;

        private final C cipher;

        public Triple(K key, V value, C cipher) {
            this.key = key;
            this.value = value;
            this.cipher = cipher;
        }

        public K getKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public V getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public C getCipher() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
