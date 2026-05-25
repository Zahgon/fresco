package dk.alexandra.fresco.tools.ot.otextension;

import dk.alexandra.fresco.framework.util.Pair;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.tools.ot.base.RotBatch;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Class implementing a batched random OT protocol, allowing the sending and receiving of any type
 * of objects and of any lengths. Use the underlying random OT protocol to construct random messages
 * in a batch. Then use each of these messages as a seed to a PRG and extend them to a sufficient
 * amount of bits.
 */
public class BristolRotBatch implements RotBatch {

    private final RotFactory rot;

    private final int comSecParam;

    private final int statSecParam;

    private RotSender sender;

    private RotReceiver receiver;

    /**
     * Constructs a new random batch OT protocol and constructs the internal sender and receiver
     * objects.
     *
     * @param randomOtExtension An instance of the underlying random OT extension
     */
    public BristolRotBatch(RotFactory randomOtExtension) {
        this.rot = randomOtExtension;
        this.comSecParam = rot.getResources().getComputationalSecurityParameter();
        this.statSecParam = rot.getResources().getLambdaSecurityParam();
    }

    /**
     * Compute the minimal amount of OTs we have to preprocess in order to be sure to get "minSiz",
     * <i>usable</i> OTs. This is not trivial since kbitLength+lambdaParam amount of OTs must be
     * sacrificed in the underlying process.
     *
     * @param minSize     The amount of usable OTs we wish to have in the end
     * @param kbitLength  The computational security parameter
     * @param lambdaParam The statistical security parameter
     * @return The amount of OTs that must be extended such that the transposition algorithm in
     * correlated OT with errors work.
     */
    public static int computeExtensionSize(int minSize, int kbitLength, int lambdaParam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StrictBitVector> receive(StrictBitVector choiceBits, int sizeOfEachMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Pair<StrictBitVector, StrictBitVector>> send(int numMessages, int sizeOfEachMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
