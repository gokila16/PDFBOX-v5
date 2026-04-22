package org.apache.pdfbox.text;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFTextStripper_writeText_Test {

    @Test
    void writeTextWithAddMoreFormattingTrueAndEmptyDocument() throws IOException {
        PDFTextStripper stripper = new PDFTextStripper();
        stripper.setAddMoreFormatting(true);
        PDDocument doc = new PDDocument();
        StringWriter outputStream = new StringWriter();

        stripper.writeText(doc, outputStream);

        Assertions.assertNotNull(outputStream);
        Assertions.assertEquals("", outputStream.toString());
    }

    @Test
    void writeTextWithAddMoreFormattingFalseAndEmptyDocument() throws IOException {
        PDFTextStripper stripper = new PDFTextStripper();
        stripper.setAddMoreFormatting(false);
        PDDocument doc = new PDDocument();
        StringWriter outputStream = new StringWriter();

        stripper.writeText(doc, outputStream);

        Assertions.assertNotNull(outputStream);
        Assertions.assertEquals("", outputStream.toString());
    }

    @Test
    void writeTextThrowsNPEForNullDocument() throws Exception {
        PDFTextStripper stripper = new PDFTextStripper();
        StringWriter outputStream = new StringWriter();

        Assertions.assertThrows(NullPointerException.class, () -> stripper.writeText((PDDocument) null, outputStream));
    }
}