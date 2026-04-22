package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The SetTextHorizontalScaling class and its dependencies (like PDFStreamEngine, GraphicsState, TextState)
// are assumed to be available in the classpath for compilation, even though PDFStreamEngine
// is not explicitly listed in the planned imports. The test code adheres strictly to the
// provided import list and setup instructions.

public class SetTextHorizontalScaling_process_Test {

    /**
     * Verifies that a MissingOperandException is thrown when the arguments list is empty.
     * Covers branches: Branch 1 (taken)
     */
    @Test
    void testProcessWithEmptyArgumentsThrowsMissingOperandException() throws Exception {
        // Setup:
        // The constructor expects a PDFStreamEngine, but the plan specifies null.
        // We adhere to the plan's instruction to pass null directly.
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    /**
     * Verifies that the method returns without throwing an exception when the first argument is not a COSNumber (e.g., null).
     * Covers branches: Branch 1 (not taken), Branch 2 (taken)
     */
    @Test
    void testProcessWithNonCOSNumberArgumentReturns() throws Exception {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add((COSBase) null); // Adding null as a COSBase that is not a COSNumber

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    /**
     * Verifies that a NullPointerException is thrown when the first argument is a COSNumber
     * but the PDFStreamEngine context is null.
     * Covers branches: Branch 1 (not taken), Branch 2 (not taken)
     */
    @Test
    void testProcessWithCOSNumberArgumentThrowsNullPointerException() throws Exception {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1.0");
        arguments.add(cosNumber);

        // Assertions:
        // The method under test calls getContext().getGraphicsState().getTextState().setHorizontalScaling().
        // Since 'instance' was constructed with a null PDFStreamEngine, getContext() will return null,
        // leading to a NullPointerException when getGraphicsState() is invoked on it.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}