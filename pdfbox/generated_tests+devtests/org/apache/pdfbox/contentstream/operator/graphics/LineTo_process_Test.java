package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.awt.geom.Point2D;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LineTo_process_Test {
    private Operator operator;
    private PDFGraphicsStreamEngine graphicsStreamEngine;

    @BeforeEach
    void setUp() {
        operator = Operator.getOperator(OperatorName.LINE_TO);
        graphicsStreamEngine = new PDFGraphicsStreamEngine(new org.apache.pdfbox.pdmodel.PDPage()) {
            @Override
            public Point2D.Float transformedPoint(float x, float y) {
                return new Point2D.Float(x, y);
            }
        };
    }

    @Test
    void testProcessWithValidOperands() throws IOException {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        operands.add(COSNumber.get("20"));
        
        graphicsStreamEngine.setCurrentPoint(new Point2D.Float(0, 0));
        graphicsStreamEngine.process(operator, operands);
        
        assertNotNull(graphicsStreamEngine.getCurrentPoint());
    }

    @Test
    void testProcessWithInsufficientOperands() {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            graphicsStreamEngine.process(operator, operands);
        });
        assertNotNull(exception);
    }

    @Test
    void testProcessWithNonNumberOperands() throws IOException {
        List<COSBase> operands = new ArrayList<>();
        operands.add(new COSBase() {});
        operands.add(new COSBase() {});
        
        graphicsStreamEngine.process(operator, operands);
        
        assertNotNull(graphicsStreamEngine.getCurrentPoint());
    }
}