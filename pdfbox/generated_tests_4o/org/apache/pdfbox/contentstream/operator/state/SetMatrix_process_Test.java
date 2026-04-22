package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetMatrix_process_Test {

    @Test
    public void testMissingOperandExceptionThrown() throws Exception {
        SetMatrix instance = new SetMatrix((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void testReturnOnInvalidArgumentTypes() throws Exception {
        SetMatrix instance = new SetMatrix((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("2"));
        arguments.add(COSNumber.get("3"));
        arguments.add(COSNumber.get("4"));
        arguments.add(COSNumber.get("5"));
        arguments.add(new COSBase() {
            @Override
            public Object accept(org.apache.pdfbox.cos.ICOSVisitor visitor) {
                return null;
            }
        }); // Invalid type
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void testMatrixSetInContext() throws Exception {
        SetMatrix instance = new SetMatrix((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1"));
        arguments.add(COSNumber.get("2"));
        arguments.add(COSNumber.get("3"));
        arguments.add(COSNumber.get("4"));
        arguments.add(COSNumber.get("5"));
        arguments.add(COSNumber.get("6"));
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}