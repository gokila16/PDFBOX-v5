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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MoveTo_process_Test {

    @Test
    public void processThrowsMissingOperandException() throws Exception {
        MoveTo instance = new MoveTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void processReturnsEarlyForNonCOSNumberBase0() throws IOException {
        MoveTo instance = new MoveTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(new COSBase() {
            @Override
            public <T> T accept(org.apache.pdfbox.cos.ICOSVisitor<T> visitor) throws IOException {
                return null;
            }
        });
        operands.add(COSNumber.get("1"));
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void processReturnsEarlyForNonCOSNumberBase1() throws IOException {
        MoveTo instance = new MoveTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(new COSBase() {
            @Override
            public <T> T accept(org.apache.pdfbox.cos.ICOSVisitor<T> visitor) throws IOException {
                return null;
            }
        });
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }
}