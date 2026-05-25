package dk.alexandra.fresco.lib.debug.binary;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.binary.ProtocolBuilderBinary;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.lib.debug.BinaryMarker;
import dk.alexandra.fresco.lib.debug.BinaryOpenAndPrint;
import java.io.PrintStream;
import java.util.List;

public class DefaultBinaryDebug implements BinaryDebug {

    private ProtocolBuilderBinary builder;

    public DefaultBinaryDebug(ProtocolBuilderBinary builder) {
        this.builder = builder;
    }

    @Override
    public void openAndPrint(String label, List<DRes<SBool>> toPrint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void openAndPrint(String label, List<DRes<SBool>> toPrint, PrintStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void marker(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void marker(String message, PrintStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
