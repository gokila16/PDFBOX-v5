package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetTextLeading_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsEmpty() throws Exception {
        PDRectangle mediaBox = new PDRectangle();
        PDPage page = new PDPage(mediaBox);
        // Fix for "constructor PDFStreamEngine in class org.apache.pdfbox.contentstream.PDFStreamEngine cannot be applied to given types; required: no arguments"
        // The PDFStreamEngine constructor used here should not take any arguments.
        // The anonymous subclass is still needed because PDFStreamEngine is abstract.
        PDFStreamEngine engine = new PDFStreamEngine() {
            @Override
            protected void processOperator(Operator operator, List<COSBase> operands) throws IOException {
                // No-op for this test, as we are only testing the SetTextLeading operator's process method
                // and not the engine's general operator processing.
            }
        };
        SetTextLeading instance = new SetTextLeading(engine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }
}