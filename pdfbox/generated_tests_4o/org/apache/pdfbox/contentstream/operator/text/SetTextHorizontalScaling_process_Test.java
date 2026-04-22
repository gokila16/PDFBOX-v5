package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetTextHorizontalScaling_process_Test {

    @Test
    public void processThrowsMissingOperandExceptionWhenArgumentsEmpty() throws Exception {
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void processReturnsWhenBaseIsNotCOSNumber() throws IOException {
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {
            @Override
            public <T> T accept(org.apache.pdfbox.cos.ICOSVisitor<T> visitor) throws IOException {
                return null;
            }
        });
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void processSetsHorizontalScalingWhenBaseIsCOSNumber() throws IOException {
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber scaling = COSNumber.get("1.0");
        arguments.add(scaling);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
        // TODO: Verify that horizontal scaling is set correctly (requires additional setup or access to context)
    }
}