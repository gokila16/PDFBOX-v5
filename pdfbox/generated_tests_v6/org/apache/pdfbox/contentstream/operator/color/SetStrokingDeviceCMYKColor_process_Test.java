package org.apache.pdfbox.contentstream.operator.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.color.SetStrokingDeviceCMYKColor;
import java.util.ArrayList;
import java.util.List;
import java.lang.NullPointerException;

public class SetStrokingDeviceCMYKColor_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup
        SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls & Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}