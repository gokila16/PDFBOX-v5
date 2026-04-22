package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SetFontAndSize_process_Test {

    @Test
    @DisplayName("missingOperandExceptionIsThrownWhenArgumentsSizeIsLessThanTwo")
    void missingOperandExceptionIsThrownWhenArgumentsSizeIsLessThanTwo() throws Exception {
        org.apache.pdfbox.contentstream.operator.text.SetFontAndSize instance = new org.apache.pdfbox.contentstream.operator.text.SetFontAndSize((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSBase cosBase = COSNumber.get("1.0");
        arguments.add(cosBase);

        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    @DisplayName("doesNotThrowExceptionWhenFirstArgumentIsNotCOSName")
    void doesNotThrowExceptionWhenFirstArgumentIsNotCOSName() throws Exception {
        org.apache.pdfbox.contentstream.operator.text.SetFontAndSize instance = new org.apache.pdfbox.contentstream.operator.text.SetFontAndSize((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSBase nonCOSName = COSNumber.get("10");
        COSBase cosNumber = COSNumber.get("12.0");
        arguments.add(nonCOSName);
        arguments.add(cosNumber);

        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}