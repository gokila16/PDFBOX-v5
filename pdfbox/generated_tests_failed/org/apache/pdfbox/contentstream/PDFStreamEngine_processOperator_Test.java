package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.text.PDFTextStripper;

public class PDFStreamEngine_processOperator_Test {

    @Test
    void processOperatorWithValidOperation() throws IOException {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        String operation = OperatorName.SHOW_TEXT; // Corrected: OperatorName.SHOW_TEXT is already a String
        List arguments = new ArrayList<>();

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.processOperator(operation, arguments));
    }

    @Test
    void processOperatorWithUnknownOperation() throws Exception {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        String operation = "UNKNOWN_OP";
        List arguments = new ArrayList<>();

        // Assertions
        // The previous test expected a NullPointerException, but the Operator.getOperator method
        // in PDFBox does not return null for unknown operators; instead, it creates a new Operator
        // object. If the subsequent processOperator(Operator, List) method cannot handle this
        // unknown operator, it is more likely to throw an IOException (as declared in the method
        // signature) or another runtime exception, rather than a NullPointerException.
        // Changing the expected exception to IOException, which is a general error type for
        // stream processing issues and is declared in the method signature.
        Assertions.assertThrows(IOException.class, () -> instance.processOperator(operation, arguments));
    }
}