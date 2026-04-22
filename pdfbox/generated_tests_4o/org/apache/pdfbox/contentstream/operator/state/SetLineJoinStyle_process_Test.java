package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetLineJoinStyle_process_Test {

    @Test
    public void throwMissingOperandExceptionWhenArgumentsEmpty() throws Exception {
        SetLineJoinStyle instance = new SetLineJoinStyle((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void returnEarlyWhenArgumentsNotCOSNumber() throws Exception {
        SetLineJoinStyle instance = new SetLineJoinStyle((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {
            @Override
            public Object accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException {
                return null;
            }
        });
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void setLineJoinStyleWhenValidCOSNumber() throws Exception {
        SetLineJoinStyle instance = new SetLineJoinStyle((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber number = COSNumber.get("1");
        arguments.add(number);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
        // Additional assertions would be needed to verify the state change in the graphics state, but this is not possible without further method access.
    }
}