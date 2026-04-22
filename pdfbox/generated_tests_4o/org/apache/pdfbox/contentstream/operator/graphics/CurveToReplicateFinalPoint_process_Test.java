package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.awt.geom.Point2D;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CurveToReplicateFinalPoint_process_Test {

    @Test
    public void testThrowsMissingOperandException() throws Exception {
        CurveToReplicateFinalPoint instance = new CurveToReplicateFinalPoint((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void testReturnsEarlyForInvalidArrayTypes() throws Exception {
        CurveToReplicateFinalPoint instance = new CurveToReplicateFinalPoint((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        operands.add(new COSBase() {
            @Override
            public <T> T accept(org.apache.pdfbox.cos.ICOSVisitor<T> visitor) throws IOException {
                return null;
            }
        }); // Invalid type
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void testCurveToExecution() throws Exception {
        CurveToReplicateFinalPoint instance = new CurveToReplicateFinalPoint((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        operands.add(COSNumber.get("4"));
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }
}