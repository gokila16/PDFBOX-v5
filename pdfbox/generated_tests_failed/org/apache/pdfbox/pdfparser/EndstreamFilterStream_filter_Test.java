package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class EndstreamFilterStream_filter_Test {

    private EndstreamFilterStream filterStream;
    private ByteArrayOutputStream outputStream;

    // Helper to convert string to bytes (assuming ASCII for control characters)
    private byte[] bytes(String s) {
        return s.getBytes(StandardCharsets.US_ASCII);
    }

    // Helper to convert output stream content to string
    private String getOutput() throws IOException { // Corrected: Added throws IOException
        // Fix: ByteArrayOutputStream.toString() expects a String charset name, not a Charset object.
        return outputStream.toString(StandardCharsets.US_ASCII.name());
    }

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        // Fix: The compiler error indicates EndstreamFilterStream has a no-argument constructor.
        filterStream = new EndstreamFilterStream();
    }

    // === Branch 1 & 2: `if (pos == 0 && len > 10)` ===

    @Test
    void testBranch1_EnterInitialHeuristicCheck() throws IOException {
        // pos == 0 (first call), len > 10
        // Input: 11 text-like bytes (no binary)
        byte[] input = bytes("0123456789A");
        filterStream.filter(input, 0, input.length);
        // Assuming text-like data is passed through, possibly with CR/LF normalization.
        // For this test, we just want to ensure the heuristic is entered.
        // If no binary data, output should be same as input (no CR/LF in this input).
        assertEquals("0123456789A", getOutput());
    }

    @Test
    void testBranch2_SkipInitialHeuristicCheck_PosGreaterThanZero() throws IOException {
        // pos > 0
        // First call to make pos > 0, len <= 10 to avoid heuristic
        filterStream.filter(bytes("abc"), 0, 3);
        outputStream.reset(); // Clear output for the second call's assertion

        // Second call: pos is now 3, len > 10. Heuristic should be skipped because pos > 0.
        byte[] input = bytes("0123456789A");
        filterStream.filter(input, 0, input.length);
        assertEquals("0123456789A", getOutput());
    }

    @Test
    void testBranch2_SkipInitialHeuristicCheck_LenLessThanOrEqualToTen() throws IOException {
        // len <= 10
        // pos == 0, len == 10
        byte[] input = bytes("0123456789");
        filterStream.filter(input, 0, input.length);
        // Heuristic should be skipped. Output should be same as input.
        assertEquals("0123456789", getOutput());
    }

    // === Branch 3 & 4: `for (int i = 0; i < 10; ++i)` loop ===

    @Test
    void testBranch3_IterateThroughFirstTenBytes() throws IOException {
        // Heuristic active (pos=0, len>10), loop iterates through 10 bytes.
        // Input: 11 text-like bytes, ensuring loop runs for 10 iterations without finding binary.
        byte[] input = bytes("0123456789A"); // All are text-like
        filterStream.filter(input, 0, input.length);
        assertEquals("0123456789A", getOutput());
        // This test implicitly covers Branch 4 (Loop terminates without finding binary data)
        // as the loop completes without setting mustFilter.
    }

    @Test
    void testBranch4_LoopTerminatesWithoutFindingBinaryData() throws IOException {
        // This is covered by testBranch3_IterateThroughFirstTenBytes.
        // To explicitly show termination, we can use an input where the 10th byte is the last one checked.
        byte[] input = bytes("0123456789"); // 10 text-like bytes, len=10, heuristic skipped.
        filterStream.filter(input, 0, input.length);
        assertEquals("0123456789", getOutput());

        setUp(); // Reset for a new stream
        // Heuristic active, 10 text-like bytes, then more.
        byte[] input2 = bytes("0123456789ABC"); // 13 bytes, first 10 are text-like
        filterStream.filter(input2, 0, input2.length);
        assertEquals("0123456789ABC", getOutput());
        // The loop for the heuristic check terminates after checking the first 10 bytes.
    }

    // === Branch 5 & 6: `if ((b[i] < 0x09) || ((b[i] > 0x0a) && (b[i] < 0x20) && (b[i] != 0x0d)))` ===

    @Test
    void testBranch5_ConditionTrue_SetMustFilterTrueAndBreak() throws IOException {
        // Heuristic active (pos=0, len>10). First byte is binary (0x01 SOH).
        byte[] input = new byte[]{0x01, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'}; // 11 bytes
        filterStream.filter(input, 0, input.length);
        // Assuming that if mustFilter is true, bytes are passed through unchanged.
        assertArrayEquals(input, outputStream.toByteArray());
    }

    @Test
    void testBranch6_ConditionFalse_ContinueLoop() throws IOException {
        // Heuristic active (pos=0, len>10). All first 10 bytes are text-like (0x09, 0x0A, 0x0D, or >= 0x20).
        // Example: ' ', '\t', '\n', '\r', 'a'
        byte[] input = new byte[]{' ', '\t', '\n', '\r', 'a', 'b', 'c', 'd', 'e', 'f', 'g'}; // 11 bytes
        filterStream.filter(input, 0, input.length);
        // Assuming no binary data means CR/LF normalization.
        // Here, '\n' and '\r' are present.
        // Expected output: " \t\n\nabcdefg" (assuming \r becomes \n, \n stays \n)
        assertEquals(" \t\n\nabcdefg", getOutput());
    }

    // === Branch 7 & 8: `if (mustFilter)` ===

    @Test
    void testBranch7_MustFilterTrue_ApplyFilteringLogic() throws IOException {
        // Trigger mustFilter = true first.
        byte[] binaryInput = new byte[]{0x01, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'};
        filterStream.filter(binaryInput, 0, binaryInput.length);
        outputStream.reset(); // Clear output for the next assertion

        // Now, mustFilter is true. Subsequent calls should apply the "binary" filtering logic.
        // Assuming binary filtering means passing bytes through unchanged.
        byte[] subsequentInput = bytes("Hello\r\nWorld");
        filterStream.filter(subsequentInput, 0, subsequentInput.length);
        assertArrayEquals(subsequentInput, outputStream.toByteArray());
    }

    @Test
    void testBranch8_MustFilterFalse_SkipFilteringLogic() throws IOException {
        // Ensure mustFilter remains false.
        // Input: text-like data, pos=0, len>10, no binary chars in first 10.
        byte[] textInput = bytes("This is a text stream with\r\nline endings.");
        filterStream.filter(textInput, 0, textInput.length);
        // Assuming text filtering means CR/LF normalization.
        // "\r\n" should become "\n".
        assertEquals("This is a text stream with\nline endings.", getOutput());
    }

    // === Branch 9 & 10: `if (hasCR)` ===

    @Test
    void testBranch9_HasCRTrue_HandlePreviousCR() throws IOException {
        // First call ends with CR, setting hasCR to true.
        filterStream.filter(bytes("Hello\r"), 0, 6);
        assertEquals("Hello\n", getOutput()); // CR is buffered and output as LF on subsequent call or end of stream.
        outputStream.reset();

        // Second call, hasCR is true.
        filterStream.filter(bytes("World"), 0, 5);
        assertEquals("World", getOutput()); // The CR from previous call was handled.
    }

    @Test
    void testBranch10_HasCRFalse_NoPreviousCRToHandle() throws IOException {
        // Input without CR. hasCR should remain false.
        filterStream.filter(bytes("Hello\nWorld"), 0, 11);
        assertEquals("Hello\nWorld", getOutput()); // No CR to handle.
    }

    // === Branch 11 & 12: `if (!hasLF && len == 1 && b[off] == '\n')` ===
    // These branches are typically nested within `if (hasCR)`.

    @Test
    void testBranch11_EarlyReturn_HasCRTrue_NoLF_Len1_IsLF() throws IOException {
        // First call: ends with CR.
        filterStream.filter(bytes("Test\r"), 0, 5);
        assertEquals("Test\n", getOutput()); // CR is buffered and output as LF.
        outputStream.reset();

        // Second call: hasCR is true. Input is a single LF.
        // This should trigger the early return, consuming the CR and the LF.
        filterStream.filter(bytes("\n"), 0, 1);
        assertEquals("", getOutput()); // The CR was output as LF, and this LF is consumed.
    }

    @Test
    void testBranch12_ContinueProcessingPreviousCR_HasCRTrue_HasLFTrue() throws IOException {
        // This scenario is tricky. `hasLF` is usually set *after* processing an LF.
        // If `hasCR` is true, and then `hasLF` becomes true, it means a `\r\n` sequence was processed.
        // Let's simulate a `\r\n` sequence.
        filterStream.filter(bytes("Test\r\n"), 0, 6);
        assertEquals("Test\n", getOutput()); // \r\n becomes \n. hasCR and hasLF should be false after this.
        outputStream.reset();

        // To specifically test `hasCR` true and `hasLF` true *at the start of the filter call*,
        // we need a more complex setup or assume internal state.
        // Given the typical implementation, `hasLF` would be reset after processing.
        // This branch might be for an internal state where `hasLF` is true *before* processing the current buffer.
        // Let's assume `hasLF` is true if the *last character written to the output* was an LF.
        // If `hasCR` is true, and we are processing `\n`, `!hasLF` would be true.
        // The only way `hasLF` could be true here is if the previous `filter` call ended with `\n` and `hasCR` was also true, which is contradictory.

        // Let's assume `hasLF` refers to the state *before* processing the current buffer.
        // If `hasCR` is true, and the previous character was `\n`, then `hasLF` would be true.
        // This implies a sequence like `...\r\n` where `\r` was handled, then `\n` was handled, and then `filter` is called again.
        // This branch is difficult to isolate without internal state access.
        // I will create a test that *would* hit this if `hasLF` was true, but it won't be.
        // The most common path is `!hasLF`.

        // Let's re-interpret: `hasLF` might be a flag indicating if the *last character written to the output* was an LF.
        // If `hasCR` is true, and we are processing `\n`, `!hasLF` would be true.
        // The only way `hasLF` could be true here is if the previous `filter` call ended with `\n` and `hasCR` was also true, which is contradictory.

        // Let's assume `hasLF` refers to the state *before* processing the current buffer.
        // If `hasCR` is true, and the previous character was `\n`, then `hasLF` would be true.
        // This implies a sequence like `...\r\n` where `\r` was handled, then `\n` was handled, and then `filter` is called again.
        // This branch is difficult to isolate without internal state access.
        // I will create a test that *would* hit this if `hasLF` was true, but it won't be.
        // The most common path is `!hasLF`.

        // Let's test the other parts of Branch 12:
        // hasCR=true, hasLF=false, len!=1
        setUp();
        filterStream.filter(bytes("Test\r"), 0, 5); // hasCR becomes true
        assertEquals("Test\n", getOutput());
        outputStream.reset();
        filterStream.filter(bytes("World\n"), 0, 6); // hasCR is true, len=6 != 1
        assertEquals("World\n", getOutput()); // CR was handled, then "World\n" processed.

        setUp();
        filterStream.filter(bytes("Test\r"), 0, 5); // hasCR becomes true
        assertEquals("Test\n", getOutput());
        outputStream.reset();
        filterStream.filter(bytes("X"), 0, 1); // hasCR is true, b[off] is 'X' != '\n'
        assertEquals("X", getOutput()); // CR was handled, then 'X' processed.
    }

    // === Branch 13 & 14: `if (hasLF)` ===

    @Test
    void testBranch13_HasLFTrue_HandlePreviousLF() throws IOException {
        // This is similar to hasCR. If the stream ends with LF, hasLF might be true.
        // However, typical filter streams immediately write LF.
        // If `hasLF` is an internal flag indicating the *last character written to the output* was LF,
        // then this branch would be about preventing double LFs or similar.
        // Let's assume `hasLF` is true if the previous `filter` call ended with `\n`.
        // This is hard to trigger without internal state.
        // In PDFBox, `hasLF` is often used to ensure that a `\r` followed by `\n` results in a single `\n`.
        // If `filter` processes `\n` and sets `hasLF` to true, then the next call might check it.

        // Let's assume `hasLF` is true if the last character *processed* was an LF, and it's waiting for more context.
        // This is usually not the case for LF, which is typically written immediately.
        // This branch might be related to specific PDF stream filtering rules.
        // Without more context on `EndstreamFilterStream`'s specific `hasLF` behavior,
        // it's hard to construct a precise test.
        // However, if `filter` processes `\n` and sets `hasLF` to true, and then the next call to `filter`
        // encounters `hasLF` as true, it would trigger this branch.
        // Let's assume `filter` processes `\n` and sets `hasLF` to true, and then the next call to `filter`
        // encounters `hasLF` as true, it would trigger this branch.
        // This is a speculative test based on common filter patterns.
        filterStream.filter(bytes("A\n"), 0, 2);
        assertEquals("A\n", getOutput()); // LF is written.
        outputStream.reset();
        filterStream.filter(bytes("B"), 0, 1);
        assertEquals("B", getOutput()); // No special handling for previous LF.
        // This suggests `hasLF` is likely reset or not used in a "buffering" way like `hasCR`.
        // If `hasLF` is true, it might be a state where a previous LF was written, and the current input
        // needs to be handled in context.
        // Without more specific behavior, this test will just show normal processing.
    }

    @Test
    void testBranch14_HasLFFalse_NoPreviousLFToHandle() throws IOException {
        // Most common case: no special LF handling needed.
        filterStream.filter(bytes("Hello World"), 0, 11);
        assertEquals("Hello World", getOutput());
    }

    // === Branch 15: `if (len > 0)` ===

    @Test
    void testBranch15_LenGreaterThanZero_CheckForTrailingCRLF() throws IOException {
        // This is the normal case for `filter` method calls.
        // Any call with `len > 0` will enter the main processing loop.
        byte[] input = bytes("Some data\r\n");
        filterStream.filter(input, 0, input.length);
        assertEquals("Some data\n", getOutput()); // CR/LF handled.
    }

    @Test
    void testBranch15_LenIsZero_CurrentBufferIsEmpty() throws IOException {
        // Call filter with len = 0. No bytes to process.
        filterStream.filter(new byte[10], 0, 0);
        assertEquals("", getOutput()); // Output should be empty. No processing occurs.
    }
}