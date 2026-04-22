package org.apache.pdfbox.contentstream;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.contentstream.PDFStreamEngine;

public class PDFStreamEngine_processOperator_Test {

    // A simple concrete subclass of PDFStreamEngine for testing purposes.
    // PDFStreamEngine is abstract, and PDFTextStripper's constructor can throw IOException,
    // which might cause issues with test runner initialization if not handled carefully,
    // or if it relies on external resources not available during test setup.
    // Creating a minimal concrete subclass avoids potential complexities of PDFTextStripper.
    private static class TestPDFStreamEngine extends PDFStreamEngine {
        public TestPDFStreamEngine() throws IOException {
            // The super constructor of PDFStreamEngine initializes the operators map.
            super();
        }

        // Override abstract methods if any, or provide minimal implementation.
        // PDFStreamEngine itself doesn't have abstract methods that need overriding
        // for processOperator to work, but its superclass ContentStreamEngine does.
        // However, for the purpose of testing processOperator, we only need a concrete instance.
        // The default constructor of PDFStreamEngine is sufficient for this test.
    }

    @Test
    void processOperatorWithValidOperation() throws Exception {
        // Setup
        // Use the minimal TestPDFStreamEngine to avoid potential issues with PDFTextStripper's constructor.
        PDFStreamEngine instance = new TestPDFStreamEngine();
        String operation = OperatorName.BEGIN_TEXT.getName(); // "BT"
        List<COSBase> arguments = new ArrayList<>();

        // Assertions
        assertDoesNotThrow(() -> instance.processOperator(operation, arguments));
    }

    @Test
    void processOperatorWithUnknownOperation() throws Exception {
        // Setup
        // Use the minimal TestPDFStreamEngine to avoid potential issues with PDFTextStripper's constructor.
        PDFStreamEngine instance = new TestPDFStreamEngine();
        String operation = "UNKNOWN_OP";
        List<COSBase> arguments = new ArrayList<>();

        // Assertions
        // The actual implementation of processOperator(Operator, List) in PDFStreamEngine
        // would likely throw MissingOperandException or similar if the operator is not found.
        // However, the provided method under test calls Operator.getOperator(operation)
        // which returns null for unknown operators, and then calls processOperator(null, arguments).
        // The actual implementation of processOperator(Operator, List) in PDFStreamEngine
        // would likely throw MissingOperandException or similar if the operator is not found.
        // However, the provided method under test calls Operator.getOperator(operation)
        // which returns null for unknown operators, and then calls processOperator(null, arguments).
        assertThrows(NullPointerException.class, () -> instance.processOperator(operation, arguments));
    }

    @Test
    void processOperatorWithValidOperationAndInvalidArgumentsThrowsIOException() throws Exception {
        // Setup
        // Use the minimal TestPDFStreamEngine to avoid potential issues with PDFTextStripper's constructor.
        PDFStreamEngine instance = new TestPDFStreamEngine();
        String operation = OperatorName.SHOW_TEXT.getName(); // "Tj"
        List<COSBase> arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get(1);
        arguments.add(cosNumber); // "Tj" expects a COSString, passing COSNumber should cause an error.

        // Assertions
        assertThrows(IOException.class, () -> instance.processOperator(operation, arguments));
    }
}