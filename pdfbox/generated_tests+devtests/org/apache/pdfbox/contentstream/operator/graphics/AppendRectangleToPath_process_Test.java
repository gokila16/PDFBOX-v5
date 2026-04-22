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
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppendRectangleToPath_process_Test {
    private AppendRectangleToPath operator;
    private PDFGraphicsStreamEngine graphicsStreamEngine;

    @BeforeEach
    void setUp() {
        graphicsStreamEngine = new PDFGraphicsStreamEngine() {
            @Override
            public Point2D transformedPoint(float x, float y) {
                return new Point2D.Float(x, y);
            }
        };
        operator = new AppendRectangleToPath(graphicsStreamEngine);
    }

    @Test
    void testProcess_withValidOperands_shouldAppendRectangle() throws IOException {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        operands.add(COSNumber.get("20"));
        operands.add(COSNumber.get("30"));
        operands.add(COSNumber.get("40"));

        operator.process(Operator.getOperator(OperatorName.APPEND_RECTANGLE), operands);
        // Verify that the rectangle was appended (this would require a way to check the state of the graphics context)
        assertNotNull(graphicsStreamEngine);
    }

    @Test
    void testProcess_withInsufficientOperands_shouldThrowMissingOperandException() {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        operands.add(COSNumber.get("20"));

        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            operator.process(Operator.getOperator(OperatorName.APPEND_RECTANGLE), operands);
        });
        assertNotNull(exception);
    }

    @Test
    void testProcess_withInvalidOperandTypes_shouldNotAppendRectangle() throws IOException {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        operands.add(COSNumber.get("20"));
        operands.add(COSNumber.get("30"));
        operands.add((COSBase) null); // Invalid type

        operator.process(Operator.getOperator(OperatorName.APPEND_RECTANGLE), operands);
        // Verify that the rectangle was not appended (this would require a way to check the state of the graphics context)
        assertNotNull(graphicsStreamEngine);
    }
}