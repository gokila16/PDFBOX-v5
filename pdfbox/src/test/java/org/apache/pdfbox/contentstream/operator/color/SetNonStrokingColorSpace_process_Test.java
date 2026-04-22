package org.apache.pdfbox.contentstream.operator.color;

import org.junit.jupiter.api.*;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.cos.COSName;

public class SetNonStrokingColorSpace_process_Test {

    @Test
    void processWithEmptyArguments() throws IOException {
        // Setup:
        // PDFStreamEngine is needed for the constructor of SetNonStrokingColorSpace (via ColorOperator)
        // The plan specifies /* PDFStreamEngine */null, so we use null.
        SetNonStrokingColorSpace instance = new SetNonStrokingColorSpace((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls:
        instance.process(operator, arguments);

        // Assertions:
        // No exception is thrown, indicating the method returned normally as expected.
        // Due to constraints, no further state changes or return values can be asserted.
    }

    @Test
    void processWithNonCOSNameFirstArgument() throws IOException {
        // Setup:
        // PDFStreamEngine is needed for the constructor of SetNonStrokingColorSpace (via ColorOperator)
        // The plan specifies /* PDFStreamEngine */null, so we use null.
        SetNonStrokingColorSpace instance = new SetNonStrokingColorSpace((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        // COSBase is abstract, so an anonymous subclass is created.
        // COSName cannot be constructed under the given rules, so any other COSBase will satisfy the condition.
        COSBase nonCOSNameBase = new COSBase() {
            @Override
            public void writePDF(OutputStream output) throws IOException {
                // No-op implementation for testing purposes
            }
        };
        arguments.add(nonCOSNameBase);

        // Method calls:
        instance.process(operator, arguments);

        // Assertions:
        // No exception is thrown, indicating the method returned normally as expected.
        // Due to constraints, no further state changes or return values can be asserted.
    }
}