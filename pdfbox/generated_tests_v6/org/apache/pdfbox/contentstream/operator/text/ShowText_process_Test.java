package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class ShowText_process_Test {

    @Test
    void processWithValidStringArgumentAndNullContextThrowsNPE() throws Exception {
        // Setup
        org.apache.pdfbox.contentstream.operator.text.ShowText instance = new org.apache.pdfbox.contentstream.operator.text.ShowText((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        COSString string = COSString.parseHex("48656C6C6F");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(string);

        // Assertions
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithEmptyArgumentsListDoesNothing() throws Exception {
        // Setup
        org.apache.pdfbox.contentstream.operator.text.ShowText instance = new org.apache.pdfbox.contentstream.operator.text.ShowText((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Assertions
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithNullFirstArgumentDoesNothing() throws Exception {
        // Setup
        org.apache.pdfbox.contentstream.operator.text.ShowText instance = new org.apache.pdfbox.contentstream.operator.text.ShowText((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add((COSBase) null);

        // Assertions
        assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}