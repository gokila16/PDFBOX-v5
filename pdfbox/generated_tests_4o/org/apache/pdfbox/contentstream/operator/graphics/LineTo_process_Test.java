package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.awt.geom.Point2D;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDPage;

public class LineTo_process_Test {

    @Test
    public void testMissingOperandException() throws Exception {
        LineTo instance = new LineTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void testReturnWhenFirstOperandIsNotCOSNumber() throws IOException {
        LineTo instance = new LineTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(new COSBase() {
            @Override
            public Object accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException {
                return null;
            }
        });
        operands.add(COSNumber.get("1"));
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void testReturnWhenSecondOperandIsNotCOSNumber() throws IOException {
        LineTo instance = new LineTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(new COSBase() {
            @Override
            public Object accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException {
                return null;
            }
        });
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void testLineToWithoutInitialMoveTo() throws IOException {
        LineTo instance = new LineTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        PDFGraphicsStreamEngine context = new PDFGraphicsStreamEngine((PDPage) null) {
            public Point2D.Float transformedPoint(float x, float y) { return new Point2D.Float(x, y); }
            public Point2D getCurrentPoint() { return null; }
            public void moveTo(float x, float y) {}
            public void lineTo(float x, float y) {}
            public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) {}
        };
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void testLineToWithInitialMoveTo() throws IOException {
        LineTo instance = new LineTo((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        PDFGraphicsStreamEngine context = new PDFGraphicsStreamEngine((PDPage) null) {
            public Point2D.Float transformedPoint(float x, float y) { return new Point2D.Float(x, y); }
            public Point2D getCurrentPoint() { return new Point2D.Float(0, 0); }
            public void moveTo(float x, float y) {}
            public void lineTo(float x, float y) {}
            public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) {}
        };
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }
}