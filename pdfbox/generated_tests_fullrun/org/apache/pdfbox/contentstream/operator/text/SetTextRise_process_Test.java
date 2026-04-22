package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SetTextRise_process_Test {

    @Test
    void processWithEmptyArguments() throws IOException {
        // Setup:
        SetTextRise instance = new SetTextRise(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithNonCOSNumberFirstArgument() throws IOException {
        // Setup:
        SetTextRise instance = new SetTextRise(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        // The anonymous subclass of COSBase must implement its abstract method accept(ICOSVisitor).
        COSBase nonNumberBase = new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException {
                // This method is not relevant for the test of SetTextRise.process,
                // as the method under test only checks the type of COSBase, not its visitor pattern.
                // An empty implementation is sufficient for compilation.
            }
        };
        arguments.add(nonNumberBase);

        // Assertions:
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithCOSNumberFirstArgument() throws IOException {
        // Setup:
        SetTextRise instance = new SetTextRise(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber number = COSNumber.get("10.5");
        arguments.add(number);

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}