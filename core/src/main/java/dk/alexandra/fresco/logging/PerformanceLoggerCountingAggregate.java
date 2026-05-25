package dk.alexandra.fresco.logging;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An aggregator of {@link PerformanceLogger}s.
 */
public class PerformanceLoggerCountingAggregate implements PerformanceLogger {

    private List<PerformanceLogger> performanceLoggers = new ArrayList<>();

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Long> getLoggedValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a performance logger to this.
     *
     * @param performanceLogger the sub logger to add.
     */
    public void add(PerformanceLogger performanceLogger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
