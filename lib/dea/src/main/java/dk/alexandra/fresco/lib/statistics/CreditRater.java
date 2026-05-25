package dk.alexandra.fresco.lib.statistics;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.lib.common.compare.Comparison;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.math.AdvancedNumeric;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Application for performing credit rating.
 *
 * <p>Given a dataset (a vector of values) and a credit rating function (a set of intervals for
 * each
 * value) will calculate the combined score.
 */
public class CreditRater implements Computation<SInt, ProtocolBuilderNumeric> {

    private List<DRes<SInt>> values;

    private List<List<DRes<SInt>>> intervals;

    private List<List<DRes<SInt>>> intervalScores;

    /**
     * Construct a new CreditRater.
     *
     * @throws IllegalArgumentException if the intervals, values and intervalScores does not have the
     *                                  same length
     */
    public CreditRater(List<DRes<SInt>> values, List<List<DRes<SInt>>> intervals, List<List<DRes<SInt>>> intervalScores) {
        this.values = values;
        this.intervals = intervals;
        this.intervalScores = intervalScores;
        if (!consistencyCheck()) {
            throw new IllegalArgumentException("Inconsistent data");
        }
    }

    /**
     * Verify that the input values are consistent, i.e. the there is an interval for each value
     *
     * @return If the input is consistent.
     */
    private boolean consistencyCheck() {
        return this.values.size() == this.intervals.size() && this.intervals.size() == (this.intervalScores.size());
    }

    @Override
    public DRes<SInt> buildComputation(ProtocolBuilderNumeric sequential) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ComputeIntervalScore implements Computation<SInt, ProtocolBuilderNumeric> {

        private final List<DRes<SInt>> interval;

        private final DRes<SInt> value;

        private final List<DRes<SInt>> scores;

        /**
         * Given a value and scores for an interval, will lookup the score for the value.
         *
         * @param value    The value to lookup
         * @param interval The interval definition
         * @param scores   The scores for each interval
         */
        ComputeIntervalScore(List<DRes<SInt>> interval, DRes<SInt> value, List<DRes<SInt>> scores) {
            this.interval = interval;
            this.value = value;
            this.scores = scores;
        }

        @Override
        public DRes<SInt> buildComputation(ProtocolBuilderNumeric rootBuilder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
