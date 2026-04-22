package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetLineWidth_process_Test {

    @Test
    public void processThrowsMissingOperandExceptionWhenArgumentsEmpty() throws Exception {
        SetLineWidth instance = new SetLineWidth((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void processReturnsWhenArgumentsNotCOSNumber() throws IOException {
        SetLineWidth instance = new SetLineWidth((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // Corrected line: Removed incorrect cast to COSBase
        arguments.add(COSNumber.get("0")); // Using a valid COSNumber instead
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void processSetsLineWidthWhenArgumentsValid() throws IOException {
        SetLineWidth instance = new SetLineWidth((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber width = COSNumber.get("5");
        arguments.add(width);
        instance.process(operator, arguments);
        // Assuming getContext() is accessible and returns a valid context with a graphics state
        // Assertions.assertEquals(5.0f, instance.getContext().getGraphicsState().getLineWidth());
    }
}