package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BeginText_process_Test {

    @Test
    void process_nullContext_throwsNullPointerException() {
        // The BeginText constructor is BeginText(PDFStreamEngine context).
        // Passing null for the context will cause getContext() to return null.
        // The method under test then attempts to call methods on this null context,
        // leading to a NullPointerException.
        BeginText instance = new BeginText((PDFStreamEngine)null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        
        // The test asserts this expected NullPointerException.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}