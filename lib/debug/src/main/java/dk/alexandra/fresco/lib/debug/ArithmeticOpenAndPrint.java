package dk.alexandra.fresco.lib.debug;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * <b>NB: Use with caution as using this class will open values to all MPC parties.</b>
 *
 * This class opens a number for debugging purposes and prints a message along with the revealed
 * value(s).
 */
public class ArithmeticOpenAndPrint implements Computation<Void, ProtocolBuilderNumeric> {

    private DRes<SInt> number = null;

    private List<DRes<SInt>> vector = null;

    private Matrix<DRes<SInt>> matrix = null;

    private String label;

    private PrintStream stream;

    public ArithmeticOpenAndPrint(String label, DRes<SInt> number, PrintStream stream) {
        this.label = label;
        this.number = number;
        this.stream = stream;
    }

    public ArithmeticOpenAndPrint(String label, List<DRes<SInt>> vector, PrintStream stream) {
        this.label = label;
        this.vector = vector;
        this.stream = stream;
    }

    public ArithmeticOpenAndPrint(String label, Matrix<DRes<SInt>> matrix, PrintStream stream) {
        this.label = label;
        this.matrix = matrix;
        this.stream = stream;
    }

    @Override
    public DRes<Void> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
