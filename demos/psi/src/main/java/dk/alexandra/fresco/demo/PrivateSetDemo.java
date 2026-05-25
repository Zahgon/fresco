package dk.alexandra.fresco.demo;

import dk.alexandra.fresco.demo.cli.CmdLineUtil;
import dk.alexandra.fresco.framework.Application;
import dk.alexandra.fresco.framework.DRes;
import dk.alexandra.fresco.framework.builder.binary.Binary;
import dk.alexandra.fresco.framework.builder.binary.ProtocolBuilderBinary;
import dk.alexandra.fresco.framework.configuration.NetworkConfiguration;
import dk.alexandra.fresco.framework.sce.SecureComputationEngine;
import dk.alexandra.fresco.framework.sce.SecureComputationEngineImpl;
import dk.alexandra.fresco.framework.sce.resources.ResourcePoolImpl;
import dk.alexandra.fresco.framework.util.ByteAndBitConverter;
import dk.alexandra.fresco.framework.value.SBool;
import dk.alexandra.fresco.lib.bristol.BristolCrypto;
import dk.alexandra.fresco.suite.ProtocolSuite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.Option;

/**
 * This demonstrates how to the private set intersection problem can be solved.
 *
 * <p>It is designed for two players and requires a protocol suite that supports basic logic
 * operations.</p>
 *
 * <p>Both players input a secret 128-bit AES key (as a 32 char hex string) as well as a list of
 * secret integers. The two AES keys are xored together using 2PC. The resulting key is then used to
 * compute AES encryptions of the two lists of integers. The output (to both players) is the
 * resulting AES encryptions of the lists of integers under the xored AES key. Note that the output
 * is a single list, with the first half being encryptions of P1's inputs and the second half being
 * encryptions of P2's inputs. The players are themselves responsible for computing the actual
 * intersection.</p>
 *
 * <p>Suppose we have two players. P1 has the key 000102030405060708090a0b0c0d0e0f and a list of
 * integers, {1,3,66,1123} and P2 has the key 00112233445566778899aabbccddeeff and a list of
 * integers {2,66,112,1123}. They both want to know if there is an overlap in their lists of
 * integers, but they do not want to reveal the lists to each other.</p>
 *
 * <p>The two players can then run this application with these parameters:</p>
 *
 * <p>P1: $ java -jar privateset.jar -i2 -s dummy -p1:localhost:9994 -p2:localhost:9292
 * -key:000102030405060708090a0b0c0d0e0f -in1,3,66,1123</p>
 *
 * <p>P2: $ java -jar privateset.jar -i1 -s dummy -p1:localhost:9994 -p2:localhost:9292
 * -key:00112233445566778899aabbccddeeff -in2,66,112,1123</p>
 *
 * <p>This results in this output (at both parties):</p>
 *
 * <p>The resulting ciphertexts are result(0): c5cf1e6421d3302430b4c1e1258e23dc result(1):
 * 2f512cbe2004159f2a9f432aa23074fe result(2): a5bb0723dd40d10189b8e7e1ab383aa1 result(3):
 * 687114568afa5846470e5a5e553c639d result(4): 1f4e1f637a388bcb9984cf3d16c9243e result(5):
 * a5bb0723dd40d10189b8e7e1ab383aa1 result(6): 52cd1dbeeb5f1dce0742aebf285e1472 result(7):
 * 687114568afa5846470e5a5e553c639d</p>
 *
 * <p>The results reveal that P1 indexes 3 and 4 (66 and 1123) also exist in Player 2's input
 * list.</p>
 *
 * <p>NOTE: Using the dummy protocol suite is not secure!</p>
 */
public class PrivateSetDemo implements Application<List<List<Boolean>>, ProtocolBuilderBinary> {

    private final Boolean[] inKey;

    private final int[] inSet;

    private final int id;

    // 128 bit AES
    private static final int BLOCK_SIZE = 128;

    // chars for defining 128 bit in hex
    private static final int INPUT_LENGTH = 32;

    /**
     * Construct a new PrivateSetDemo.
     *
     * @param id the party id
     * @param key the key
     * @param set the input set
     */
    public PrivateSetDemo(int id, Boolean[] key, int[] set) {
        this.inKey = key;
        this.id = id;
        this.inSet = set;
    }

    /**
     * The main method sets up application specific command line parameters, parses command line
     * arguments. Based on the command line arguments it configures the SCE, instantiates the
     * PrivateSetDemo and runs the PrivateSetDemo on the SCE.
     */
    public static <T extends ResourcePoolImpl> void main(String[] args) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Small helper for parsing inputs.
     */
    private static int[] arrayFromString(String input) {
        String[] strings = input.split(",");
        int[] output = new int[strings.length];
        for (int i = 0; i < strings.length; i++) {
            output[i] = Integer.parseInt(strings[i]);
        }
        return output;
    }

    @Override
    public DRes<List<List<Boolean>>> buildComputation(ProtocolBuilderBinary producer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class PsiInputs {

        private final List<List<DRes<SBool>>> set1;

        private final List<List<DRes<SBool>>> set2;

        private final List<DRes<SBool>> commonKey;

        public PsiInputs(List<List<DRes<SBool>>> set1, List<List<DRes<SBool>>> set2, List<DRes<SBool>> commonKey) {
            this.set1 = set1;
            this.set2 = set2;
            this.commonKey = commonKey;
        }
    }
}
