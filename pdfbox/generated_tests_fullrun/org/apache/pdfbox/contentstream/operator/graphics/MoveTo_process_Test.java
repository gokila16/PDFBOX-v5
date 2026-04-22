package org.apache.pdfbox.contentstream.operator.graphics;

import java.awt.geom.Point2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MoveTo_process_Test {

    // 1. testProcess_MissingOperand_EmptyList
    @Test
    void testProcess_MissingOperand_EmptyList() throws Exception {
        // Setup:
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        MoveTo instance = new MoveTo(/* PDFGraphicsStreamEngine */null);

        // Method calls:
        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    // 2. testProcess_MissingOperand_OneElement
    @Test
    void testProcess_MissingOperand_OneElement() throws Exception {
        // Setup:
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1.0");
        operands.add(cosNumber);
        MoveTo instance = new MoveTo(/* PDFGraphicsStreamEngine */null);

        // Method calls:
        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    // 3. testProcess_FirstOperandNotCOSNumber
    @Test
    void testProcess_FirstOperandNotCOSNumber() throws Exception {
        // Setup:
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        // Assuming construction of concrete COSBase subclasses not explicitly listed is allowed for branch coverage.
        // COSString is a concrete subclass of COSBase.
        org.apache.pdfbox.cos.COSBase nonNumberBase0 = new org.apache.pdfbox.cos.COSString("notANumber");
        COSNumber cosNumber1 = COSNumber.get("2.0");
        operands.add(nonNumberBase0);
        operands.add(cosNumber1);
        MoveTo instance = new MoveTo(/* PDFGraphicsStreamEngine */null);

        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    // 4. testProcess_SecondOperandNotCOSNumber
    @Test
    void testProcess_SecondOperandNotCOSNumber() throws Exception {
        // Setup:
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        COSNumber cosNumber0 = COSNumber.get("1.0");
        // Assuming construction of concrete COSBase subclasses not explicitly listed is allowed for branch coverage.
        // COSString is a concrete subclass of COSBase.
        org.apache.pdfbox.cos.COSBase nonNumberBase1 = new org.apache.pdfbox.cos.COSString("notANumber");
        operands.add(cosNumber0);
        operands.add(nonNumberBase1);
        MoveTo instance = new MoveTo(/* PDFGraphicsStreamEngine */null);

        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    // 5. testProcess_HappyPath_NullGraphicsContext
    @Test
    void testProcess_HappyPath_NullGraphicsContext() throws Exception {
        // Setup:
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        COSNumber cosNumber0 = COSNumber.get("1.0");
        COSNumber cosNumber1 = COSNumber.get("2.0");
        operands.add(cosNumber0);
        operands.add(cosNumber1);
        MoveTo instance = new MoveTo(/* PDFGraphicsStreamEngine */null);

        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}