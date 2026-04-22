package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.util.NumberFormatUtil;

public class PDAbstractContentStream_setStrokingColor_2_Test {

    @Test
    void setStrokingColor_validParameters_writesToStream() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.setStrokingColor(0.0f, 0.5f, 1.0f, 0.25f);
        instance.close();

        // Assertions:
        PDStream contentStream = _page_instance.getContents();
        byte[] bytes = contentStream.getCOSObject().getStream().toByteArray();
        String actualContent = new String(bytes, StandardCharsets.US_ASCII);
        String expectedContent = NumberFormatUtil.formatFloat(0.0f) + " " + NumberFormatUtil.formatFloat(0.5f) + " " + NumberFormatUtil.formatFloat(1.0f) + " " + NumberFormatUtil.formatFloat(0.25f) + " K\n";
        assertEquals(expectedContent, actualContent);
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_cLessThanZero_throwsIllegalArgumentException() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(-0.1f, 0.5f, 0.5f, 0.5f));

        // Assertions:
        assertTrue(thrown.getMessage().contains("Parameters must be within 0..1"));
        assertTrue(thrown.getMessage().contains("(-0.10,0.50,0.50,0.50)"));
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_mGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(0.5f, 1.1f, 0.5f, 0.5f));

        // Assertions:
        assertTrue(thrown.getMessage().contains("Parameters must be within 0..1"));
        assertTrue(thrown.getMessage().contains("(0.50,1.10,0.50,0.50)"));
        instance.close();
        _doc_instance.close();
    }
}