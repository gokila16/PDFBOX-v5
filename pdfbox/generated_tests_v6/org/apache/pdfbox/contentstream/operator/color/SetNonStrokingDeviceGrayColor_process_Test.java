package org.apache.pdfbox.contentstream.operator.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.lang.NullPointerException;

class SetNonStrokingDeviceGrayColor_process_Test {

    @Test
    void testProcessThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup
        SetNonStrokingDeviceGrayColor instance = new SetNonStrokingDeviceGrayColor((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}