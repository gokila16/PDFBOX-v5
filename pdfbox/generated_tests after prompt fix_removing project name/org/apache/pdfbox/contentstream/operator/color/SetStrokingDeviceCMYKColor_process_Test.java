package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;

public class SetStrokingDeviceCMYKColor_process_Test {

    /**
     * Verifies that the method returns early when `context.isShouldProcessColorOperators()` is `false`.
     * Covers branches: Branch 1 (true path)
     */
    @Test
    void process_shouldReturnEarly_whenColorOperatorsShouldNotBeProcessed() throws IOException {
        // Setup:
        PDFStreamEngine mockPdfStreamEngine = new PDFStreamEngine() {
            @Override
            public boolean isShouldProcessColorOperators() {
                return false;
            }
            // No other methods need to be mocked as the process method should
        }; // Close the anonymous inner class here

        // Instantiate the operator under test, passing the mock engine
        SetStrokingDeviceCMYKColor operatorProcessor = new SetStrokingDeviceCMYKColor(mockPdfStreamEngine);

        // Prepare arguments (can be empty as the method should return early)
        Operator op = Operator.getOperator("K"); // Use a dummy operator
        List<COSBase> arguments = new ArrayList<>();

        // Execute:
        operatorProcessor.process(op, arguments);

        // Verify:
        // If the method returns early, no exceptions should be thrown.
        // The absence of an exception implicitly verifies the early return,
        // as further execution would likely lead to NullPointerExceptions
        // due to the basic mock setup.
    }
}