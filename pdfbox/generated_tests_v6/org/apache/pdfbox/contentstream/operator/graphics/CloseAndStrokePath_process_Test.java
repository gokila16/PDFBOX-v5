package org.apache.pdfbox.contentstream.operator.graphics;

import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import java.io.IOException;
import java.util.ArrayList;
import org.junit.jupiter.api.*;
import org.apache.pdfbox.contentstream.operator.graphics.CloseAndStrokePath; // Added import for the class under test

// The class under test, CloseAndStrokePath, is assumed to be available on the classpath
// within the same package, with a constructor that takes PDFGraphicsStreamEngine
// and a getContext() method that returns the PDFStreamEngine (or null if the constructor
// was called with null for PDFGraphicsStreamEngine).
// Its process method is implemented as specified in the test plan.

public class CloseAndStrokePath_process_Test {

    @Test
    void processThrowsNPEWhenContextIsNull() throws Exception {
        // Setup:
        CloseAndStrokePath instance = new CloseAndStrokePath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithEmptyArgumentsThrowsNPE() throws Exception {
        // Setup:
        CloseAndStrokePath instance = new CloseAndStrokePath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}