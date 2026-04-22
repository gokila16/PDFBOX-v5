package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.operator.graphics.DrawObject; // Corrected: Added import for DrawObject

// This test class assumes that the DrawObject class and its dependencies
// (like PDFGraphicsStreamEngine, PDXObject, etc.) are available in the classpath
// as part of the PDFBox library, as per the context of the problem.
// The DrawObject class itself is not defined here, only tested.
class DrawObject_process_Test {

    /**
     * Verifies that a MissingOperandException is thrown when the operands list is empty.
     * Covers branch: operands.isEmpty() -> MissingOperandException thrown.
     */
    @Test
    void processThrowsMissingOperandExceptionWhenOperandsEmpty() throws Exception {
        // Setup
        // The plan specifies DrawObject(/* PDFStreamEngine */null).
        // Since PDFStreamEngine is not in the planned imports, we pass null directly.
        // The comment serves as a type hint.
        DrawObject instance = new DrawObject(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();

        // Method calls & Assertions
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    /**
     * Verifies that the method returns early when the first operand in the list is not an instance of COSName.
     * Covers branch: !(base0 instanceof COSName) -> return.
     */
    @Test
    void processReturnsWhenFirstOperandIsNotCOSName() throws IOException {
        // Setup
        DrawObject instance = new DrawObject(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        
        // To cover the branch `!(base0 instanceof COSName)`, we need to add a COSBase
        // that is not a COSName. COSBase is abstract, and other concrete COSBase
        // subclasses (like COSInteger) are not in the planned imports.
        // Adding 'null' as an operand works because `null instanceof COSName` is false,
        // thus satisfying the condition `!(base0 instanceof COSName)`.
        operands.add(null);

        // Method calls
        // The method is expected to return early without throwing an exception.
        // If the method completes without throwing an exception, the test passes.
        instance.process(operator, operands);

        // No explicit assertion is needed as the test passes if no exception is thrown.
        // The method under test declares 'throws IOException', so the test method must also declare it.
    }
}