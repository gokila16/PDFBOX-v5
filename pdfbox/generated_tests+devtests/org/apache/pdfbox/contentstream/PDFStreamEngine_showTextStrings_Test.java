package org.apache.pdfbox.contentstream;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDFStreamEngine_showTextStrings_Test {

    private PDFStreamEngine pdfStreamEngine;

    @BeforeEach
    void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            @Override
            protected PDGraphicsState getGraphicsState() {
                PDGraphicsState graphicsState = new PDGraphicsState();
                PDTextState textState = new PDTextState();
                textState.setFontSize(12); // Set a default font size
                graphicsState.setTextState(textState);
                return graphicsState;
            }
        };
    }

    @Test
    void testShowTextStrings_withValidInput() throws IOException {
        COSArray array = new COSArray();
        array.add(COSNumber.get("100"));
        array.add(new COSString("Hello"));

        pdfStreamEngine.showTextStrings(array);

        assertNotNull(array);
    }

    @Test
    void testShowTextStrings_withEmptyArray() throws IOException {
        COSArray array = new COSArray();

        pdfStreamEngine.showTextStrings(array);

        assertNotNull(array);
    }

    @Test
    void testShowTextStrings_withNullArray() {
        assertThrows(IOException.class, () -> {
            pdfStreamEngine.showTextStrings((COSArray) null);
        });
    }
}