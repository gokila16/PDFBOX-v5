package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming MoveTo and PDFGraphicsStreamEngine are available in the classpath.
// MoveTo is in the same package as this test class.
// PDFGraphicsStreamEngine is in org.apache.pdfbox.contentstream.
// COSBase is in org.apache.pdfbox.cos.
class MoveTo_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenOperandsLessThanTwo() throws Exception {
        // Setup:
        // The constructor for MoveTo expects a PDFGraphicsStreamEngine.
        // Since PDFGraphicsStreamEngine is not in the planned imports, we use its fully qualified name
        // if it were explicitly needed as a type, but here it's just a null argument.
        MoveTo instance = new MoveTo(null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        // operands.size() is 0

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void processReturnsWhenFirstOperandIsNull() throws IOException {
        // Setup:
        MoveTo instance = new MoveTo(null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(null); // base0 is null
        operands.add(COSNumber.get("1.0")); // base1 is a COSNumber

        // Method calls:
        // No exception should be thrown, indicating an early return.
        // The test passes if no exception is thrown.
        instance.process(operator, operands);
    }

    @Test
    void processReturnsWhenSecondOperandIsNull() throws IOException {
        // Setup:
        MoveTo instance = new MoveTo(null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(COSNumber.get("1.0")); // base0 is a COSNumber
        operands.add(null); // base1 is null

        // Method calls:
        // No exception should be thrown, indicating an early return.
        // The test passes if no exception is thrown.
        instance.process(operator, operands);
    }

    @Test
    void processThrowsNullPointerExceptionWhenGraphicsContextIsNullAndOperandsAreNumbers() throws Exception {
        // Setup:
        MoveTo instance = new MoveTo(null); // This makes getGraphicsContext() return null
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(COSNumber.get("1.0"));
        operands.add(COSNumber.get("2.0"));

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}