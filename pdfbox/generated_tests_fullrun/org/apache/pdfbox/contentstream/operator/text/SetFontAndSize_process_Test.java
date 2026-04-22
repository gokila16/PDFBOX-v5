package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetFontAndSize_process_Test {

    @Test
    void shouldThrowMissingOperandExceptionWhenArgumentsLessThanTwo() throws Exception {
        SetFontAndSize instance = new SetFontAndSize(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("10"));
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void shouldReturnEarlyWhenFirstArgumentIsNotCOSName() throws IOException {
        SetFontAndSize instance = new SetFontAndSize(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("10")); // Not a COSName
        arguments.add(COSNumber.get("12"));
        // Method should complete without throwing an exception.
        // Due to constraints, direct assertion on return or internal state is not possible.
        // The test passes if no exception is thrown.
        instance.process(operator, arguments);
    }
}