package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDAbstractContentStream_fillAndStrokeEvenOdd_Test
{
    @Test
    void fillAndStrokeEvenOdd_inTextMode_throwsIllegalStateException() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.fillAndStrokeEvenOdd());
        instance.endText(); // Clean up text mode
        instance.close();
        _doc_instance.close();

        // Assertions:
        // Assertions.assertThrows(IllegalStateException.class, () -> instance.fillAndStrokeEvenOdd()) is called.
        // The assertion is part of the method calls section as per the plan.
    }

    @Test
    void fillAndStrokeEvenOdd_notInTextMode_writesOperator() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.fillAndStrokeEvenOdd();
        instance.close();
        PDStream contents = _page_instance.getContents();
        InputStream contentStream = contents.createInputStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        contentStream.transferTo(baos);
        String content = baos.toString(StandardCharsets.US_ASCII);
        _doc_instance.close();

        // Assertions:
        Assertions.assertTrue(content.contains(OperatorName.FILL_EVEN_ODD_AND_STROKE.getName()));
        Assertions.assertFalse(content.contains("BT")); // Ensure it was not in text mode
    }
}