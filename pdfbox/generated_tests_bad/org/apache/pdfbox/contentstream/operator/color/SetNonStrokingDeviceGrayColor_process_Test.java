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
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetNonStrokingDeviceGrayColor_process_Test {

    @Test
    void processWithNullContextThrowsNPE() throws Exception {
        // Setup:
        // The plan specifies constructing the instance with a null PDFStreamEngine.
        // This will cause getContext() to return null, leading to a NullPointerException
        // when context.isShouldProcessColorOperators() is called.
        SetNonStrokingDeviceGrayColor instance = new SetNonStrokingDeviceGrayColor(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls & Assertions:
        // Verifies that calling process with a null context throws a NullPointerException.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}