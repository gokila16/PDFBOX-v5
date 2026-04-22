package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.Locale;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.util.NumberFormatUtil; // Planned import, even if not explicitly used in setup

public class PDAbstractContentStream_newLineAtOffset_Test {

    @Test
    public void newLineAtOffsetThrowsIllegalStateExceptionWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float tx = 10.0f;
        float ty = 20.0f;

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.newLineAtOffset(tx, ty));
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void newLineAtOffsetWritesCorrectOperatorsWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float tx = 123.45f;
        float ty = -67.8f;
        NumberFormat format = NumberFormat.getInstance(Locale.US);
        format.setGroupingUsed(false);
        format.setMaximumFractionDigits(4);
        format.setMinimumFractionDigits(0);
        String expectedTx = format.format(tx);
        String expectedTy = format.format(ty);
        String expectedOutput = expectedTx + " " + expectedTy + " " + OperatorName.MOVE_TEXT.getName() + "\n";

        // Method calls:
        ((PDPageContentStream) instance).beginText();
        instance.newLineAtOffset(tx, ty);
        ((PDPageContentStream) instance).endText();
        instance.close();
        InputStream contentStream = _page_instance.getContents().createInputStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        contentStream.transferTo(baos);
        String actualOutput = baos.toString(StandardCharsets.US_ASCII);

        // Assertions:
        Assertions.assertTrue(actualOutput.contains(expectedOutput));
        _doc_instance.close();
    }
}