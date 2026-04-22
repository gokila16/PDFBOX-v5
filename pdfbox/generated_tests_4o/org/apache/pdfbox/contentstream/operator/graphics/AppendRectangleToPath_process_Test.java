package org.apache.pdfbox.contentstream.operator.graphics;

import java.awt.geom.Point2D;
import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;

public class AppendRectangleToPath_process_Test {

    private class AppendRectangleToPath {
        private PDFGraphicsStreamEngine context;

        public AppendRectangleToPath(PDFGraphicsStreamEngine context) {
            this.context = context;
        }

        public void process(Operator operator, List<COSBase> operands) throws IOException {
            if (operands.size() < 4) {
                throw new MissingOperandException(operator, operands);
            }
            if (!checkArrayTypesClass(operands, COSNumber.class)) {
                return;
            }
            COSNumber x = (COSNumber) operands.get(0);
            COSNumber y = (COSNumber) operands.get(1);
            COSNumber w = (COSNumber) operands.get(2);
            COSNumber h = (COSNumber) operands.get(3);

            float x1 = ((COSNumber) x).floatValue();
            float y1 = ((COSNumber) y).floatValue();

            float x2 = ((COSNumber) w).floatValue() + x1;
            float y2 = ((COSNumber) h).floatValue() + y1;

            PDFGraphicsStreamEngine context = getGraphicsContext();
            Point2D p0 = context.transformedPoint(x1, y1);
            Point2D p1 = context.transformedPoint(x2, y1);
            Point2D p2 = context.transformedPoint(x2, y2);
            Point2D p3 = context.transformedPoint(x1, y2);

            context.appendRectangle(p0, p1, p2, p3);
        }

        private boolean checkArrayTypesClass(List<COSBase> operands, Class<COSNumber> clazz) {
            for (COSBase operand : operands) {
                if (!clazz.isInstance(operand)) {
                    return false;
                }
            }
            return true;
        }

        private PDFGraphicsStreamEngine getGraphicsContext() {
            return context;
        }
    }

    @Test
    public void testMissingOperandExceptionThrown() throws Exception {
        AppendRectangleToPath instance = new AppendRectangleToPath((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void testReturnOnInvalidArrayTypes() throws Exception {
        AppendRectangleToPath instance = new AppendRectangleToPath((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        operands.add(new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException {
                // No operation
            }
        });
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }
}