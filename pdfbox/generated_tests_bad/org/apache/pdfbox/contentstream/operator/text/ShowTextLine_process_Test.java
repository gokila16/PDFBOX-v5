package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The minimal supporting classes (COSBase, OperatorName, PDFStreamEngine, Operator, ShowTextLine)
// that were previously defined within this test file are removed.
// These classes are actual PDFBox library classes and should be imported and used directly.
// Defining them locally caused "already defined in this compilation unit" errors.
// The ShowTextLine class itself is the class under test and is assumed to be
// available in the same package (org.apache.pdfbox.contentstream.operator.text)
// or an accessible package, and its actual implementation is used.

public class ShowTextLine_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup
        // ShowTextLine is the class under test. Its constructor takes a PDFStreamEngine.
        // We cast null to PDFStreamEngine to avoid ambiguity and adhere to strict constraints.
        ShowTextLine instance = new ShowTextLine((PDFStreamEngine) null);
        
        // Operator.getOperator is a public static factory method from the actual Operator class.
        Operator operator = Operator.getOperator("test");
        
        // Arguments list for the process method.
        List<COSBase> arguments = new ArrayList<>();

        // Assert that calling process with a null context throws a NullPointerException.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}