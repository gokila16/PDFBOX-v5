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
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class AppendRectangleToPath_process_Test {

    @Test
    public void processThrowsMissingOperandExceptionWhenTooFewOperands() throws Exception {
        AppendRectangleToPath instance = new AppendRectangleToPath((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void processReturnsWhenOperandsContainNonNumberTypes() throws Exception {
        AppendRectangleToPath instance = new AppendRectangleToPath((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        operands.add(new COSBase() {}); // A non-COSNumber element to trigger checkArrayTypesClass to return false
        assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void processThrowsNullPointerExceptionWhenGraphicsContextIsNull() throws Exception {
        AppendRectangleToPath instance = new AppendRectangleToPath((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        operands.add(COSNumber.get("20"));
        operands.add(COSNumber.get("30"));
        operands.add(COSNumber.get("40"));
        assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}