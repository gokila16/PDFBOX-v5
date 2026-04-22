package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetFontAndSize_process_Test {

    private Operator operator;
    private List<COSBase> arguments;

    @BeforeEach
    void setUp() {
        operator = Operator.getOperator(OperatorName.SET_FONT_AND_SIZE);
        arguments = new ArrayList<>();
    }

    @Test
    void testProcess_withValidFontAndSize() throws IOException {
        COSName fontName = COSName.getPDFName("Helvetica");
        COSNumber fontSize = COSNumber.get("12");
        arguments.add(fontName);
        arguments.add(fontSize);

        PDFStreamEngine context = new PDFStreamEngine() {
            // Create a concrete subclass to instantiate PDFStreamEngine
        };
        context.processOperator(OperatorName.SET_FONT_AND_SIZE, arguments);

        assertNotNull(context.getGraphicsState().getTextState().getFont());
        assertEquals(12, context.getGraphicsState().getTextState().getFontSize());
    }

    @Test
    void testProcess_withMissingOperands() {
        assertThrows(MissingOperandException.class, () -> {
            PDFStreamEngine context = new PDFStreamEngine() {
                // Create a concrete subclass to instantiate PDFStreamEngine
            };
            context.processOperator(OperatorName.SET_FONT_AND_SIZE, arguments);
        });
    }

    @Test
    void testProcess_withInvalidFontName() throws IOException {
        COSNumber fontSize = COSNumber.get("12");
        arguments.add(new COSName("InvalidFont")); // Invalid font name
        arguments.add(fontSize);

        PDFStreamEngine context = new PDFStreamEngine() {
            // Create a concrete subclass to instantiate PDFStreamEngine
        };
        context.processOperator(OperatorName.SET_FONT_AND_SIZE, arguments);

        assertNotNull(context.getGraphicsState().getTextState().getFont());
    }
}