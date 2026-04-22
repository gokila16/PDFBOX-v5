package org.apache.pdfbox.contentstream;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDFStreamEngine_processOperator_Test {

    @Test
    public void processOperatorWithValidOperation() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        String operation = "test";
        List arguments = new ArrayList<>();
        Assertions.assertDoesNotThrow(() -> instance.processOperator(operation, arguments));
    }

    @Test
    public void processOperatorThrowsIOException() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        String operation = "invalid";
        List arguments = new ArrayList<>();
        Assertions.assertThrows(IOException.class, () -> {
            Operator operator = Operator.getOperator(operation);
            instance.processOperator(operation, arguments);
        });
    }
}