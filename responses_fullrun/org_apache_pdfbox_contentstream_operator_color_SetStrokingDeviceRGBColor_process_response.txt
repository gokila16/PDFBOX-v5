package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetStrokingDeviceRGBColor_process_Test {

    @Test
    void throwsNullPointerExceptionWhenContextIsNull() {
        SetStrokingDeviceRGBColor instance = new SetStrokingDeviceRGBColor((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}