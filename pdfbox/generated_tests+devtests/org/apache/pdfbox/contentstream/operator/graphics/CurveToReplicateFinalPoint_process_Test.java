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

class CurveToReplicateFinalPoint_process_Test {

    private CurveToReplicateFinalPoint curveToReplicateFinalPoint;
    private Operator operator;
    private PDFGraphicsStreamEngine graphicsStreamEngine;

    @BeforeEach
    void setUp() {
        graphicsStreamEngine = new PDFGraphicsStreamEngine() {
            @Override
            public Point2D.Float transformedPoint(float x, float y) {
                return new Point2D.Float(x, y);
            }
        };
        curveToReplicateFinalPoint = new CurveToReplicateFinalPoint(graphicsStreamEngine);
        operator = Operator.getOperator(OperatorName.CURVETO);
    }

    @Test
    void process_validOperands_shouldExecuteSuccessfully() throws IOException {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        operands.add(COSNumber.get("4"));

        assertDoesNotThrow(() -> curveToReplicateFinalPoint.process(operator, operands));
    }

    @Test
    void process_insufficientOperands_shouldThrowMissingOperandException() {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));

        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            curveToReplicateFinalPoint.process(operator, operands);
        });
        assertNotNull(exception);
    }

    @Test
    void process_invalidOperandTypes_shouldNotThrowException() throws IOException {
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        operands.add(new COSBase() {}); // Invalid type

        assertDoesNotThrow(() -> curveToReplicateFinalPoint.process(operator, operands));
    }
}