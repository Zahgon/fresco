package dk.alexandra.fresco.lib.statistics;

import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.Computation;
import dk.alexandra.fresco.framework.builder.numeric.Numeric;
import dk.alexandra.fresco.framework.builder.numeric.ProtocolBuilderNumeric;
import dk.alexandra.fresco.framework.value.SInt;
import dk.alexandra.fresco.lib.common.collections.Matrix;
import dk.alexandra.fresco.lib.lp.LPTableau;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.stream.Collectors;

/**
 * A helper class used to build the LPPrefix from the SInts representing the input and outputs of
 * DEA instance and the prefix GateProducer that populates these SInts. Note that we use the words
 * "output" and "input" in terms of the DEA instance. I.e. in the way the economists use these
 * words.
 */
public class DEAPrefixBuilderMaximize implements Computation<SimpleLPPrefix, ProtocolBuilderNumeric> {

    // A value no benchmarking result should be larger than. Note the benchmarking results
    // are of the form \theta = "the factor a farmer can do better than he currently does"
    // and thus is not necessarily upper bounded.
    private static final int BENCHMARKING_BIG_M = 1000;

    private final List<List<DRes<SInt>>> basisInputs;

    private final List<List<DRes<SInt>>> basisOutputs;

    private final List<DRes<SInt>> targetInputs;

    private final List<DRes<SInt>> targetOutputs;

    public DEAPrefixBuilderMaximize(List<List<DRes<SInt>>> basisInputs, List<List<DRes<SInt>>> basisOutputs, List<DRes<SInt>> targetInputs, List<DRes<SInt>> targetOutputs) {
        this.basisInputs = basisInputs;
        this.basisOutputs = basisOutputs;
        this.targetInputs = targetInputs;
        this.targetOutputs = targetOutputs;
    }

    static ArrayList<ArrayList<DRes<SInt>>> getIdentity(int dimension, DRes<SInt> one, DRes<SInt> zero) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DRes<SimpleLPPrefix> buildComputation(ProtocolBuilderNumeric builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<List<DRes<SInt>>> addTargetToList(List<List<DRes<SInt>>> basisOutputs, List<DRes<SInt>> targetOutputs) {
        ListIterator<List<DRes<SInt>>> basisIt = basisOutputs.listIterator();
        ListIterator<DRes<SInt>> targetIt = targetOutputs.listIterator();
        List<List<DRes<SInt>>> newBasis = new LinkedList<>();
        while (basisIt.hasNext()) {
            List<DRes<SInt>> basisOutput = basisIt.next();
            DRes<SInt> targetOutput = targetIt.next();
            List<DRes<SInt>> newInputs = new ArrayList<>(basisOutput.size() + 1);
            newInputs.addAll(basisOutput);
            newInputs.add(targetOutput);
            newBasis.add(newInputs);
        }
        return newBasis;
    }

    private ArrayList<DRes<SInt>> buildVectorF(int size, int lambdas, ProtocolBuilderNumeric builder, DRes<SInt> zero) {
        Numeric numeric = builder.numeric();
        DRes<SInt> minusOne = numeric.known(BigInteger.valueOf(-1));
        DRes<SInt> minusBigM = numeric.known(BigInteger.valueOf(0 - BENCHMARKING_BIG_M));
        ArrayList<DRes<SInt>> vectorF = new ArrayList<>(size);
        int index = 0;
        // Delta has coefficient 1
        vectorF.add(minusOne);
        index++;
        // Make sure there are lambdas > 0
        while (index < lambdas + 1) {
            vectorF.add(minusBigM);
            index++;
        }
        // Slack variables do not contribute to cost
        while (index < size) {
            vectorF.add(zero);
            index++;
        }
        return vectorF;
    }

    private ArrayList<DRes<SInt>> buildVectorB(int size, List<DRes<SInt>> targetInputs, DRes<SInt> zero, DRes<SInt> one) {
        ArrayList<DRes<SInt>> vectorB = new ArrayList<>(size);
        vectorB.addAll(targetInputs);
        // For each bank output constraint B is zero
        while (vectorB.size() < size - 1) {
            vectorB.add(zero);
        }
        // For the lambda constraint B is one
        vectorB.add(one);
        return vectorB;
    }

    private ArrayList<DRes<SInt>> inputRow(List<DRes<SInt>> vflInputs, ArrayList<DRes<SInt>> slackVariables, DRes<SInt> zero) {
        ArrayList<DRes<SInt>> row = new ArrayList<>(vflInputs.size() + slackVariables.size() + 1);
        row.add(zero);
        row.addAll(vflInputs);
        row.addAll(slackVariables);
        return row;
    }

    private ArrayList<DRes<SInt>> outputRow(List<DRes<SInt>> vflOutputs, DRes<SInt> bankOutput, ArrayList<DRes<SInt>> slackVariables) {
        ArrayList<DRes<SInt>> row = new ArrayList<>(vflOutputs.size() + slackVariables.size() + 1);
        row.add(bankOutput);
        row.addAll(vflOutputs);
        row.addAll(slackVariables);
        return row;
    }

    private ArrayList<DRes<SInt>> lambdaRow(int lambdas, ArrayList<DRes<SInt>> slackVariables, DRes<SInt> zero, DRes<SInt> one) {
        ArrayList<DRes<SInt>> row = new ArrayList<>(lambdas + slackVariables.size() + 1);
        row.add(zero);
        int index = 0;
        index++;
        while (index < lambdas + 1) {
            row.add(one);
            index++;
        }
        row.addAll(slackVariables);
        return row;
    }
}
