package org.apache.pdfbox.contentstream.operator.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.PDFStreamEngine; // Required for casting null in constructor
import java.io.IOException; // Added for throws clause

public class ShowTextAdjusted_process_Test {

    @Test
    void processWithEmptyArgumentsReturnsEarly() throws Exception {
        // Setup:
        ShowTextAdjusted instance = new ShowTextAdjusted((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls:
        // Assertions:
        // The original test expected no exception, but with a null PDFStreamEngine,
        // context.getTextMatrix() would throw NullPointerException.
        // However, the method under test has early returns. If arguments are empty,
        // it returns before calling getContext().
        // This test case is correct as is, as the early return prevents NPE.
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithNonCOSArrayFirstArgumentReturnsEarly() throws Exception {
        // Setup:
        ShowTextAdjusted instance = new ShowTextAdjusted((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSBase nonArrayBase = new COSBase() {}; // Anonymous concrete subclass of abstract COSBase
        arguments.add(nonArrayBase);

        // Method calls:
        // Assertions:
        // Similar to the above, the method under test has an early return if the first argument
        // is not a COSArray. This prevents the call to getContext() and thus the NPE.
        // This test case is correct as is.
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithNullContextThrowsNullPointerException() throws Exception {
        // Setup:
        ShowTextAdjusted instance = new ShowTextAdjusted((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSArray cosArray = new COSArray();
        arguments.add(cosArray);

        // Method calls:
        // The call is wrapped in a lambda for assertThrows
        // Assertions:
        // This test correctly expects a NullPointerException because getContext() returns null,
        // and the execution flow reaches context.getTextMatrix
() or context.showTextStrings(array);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}