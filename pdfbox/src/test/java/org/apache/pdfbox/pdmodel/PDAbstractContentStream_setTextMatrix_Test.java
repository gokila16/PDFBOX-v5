package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.util.Matrix;

public class PDAbstractContentStream_setTextMatrix_Test {

    @Test
    public void setTextMatrixThrowsIllegalStateExceptionWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();

        Assertions.assertThrows(IllegalStateException.class, () -> instance.setTextMatrix(matrix));
        _doc_instance.close();
    }

    @Test
    public void setTextMatrixWritesCorrectOutputWhenInTextMode() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, outputStream);
        Matrix matrix = new Matrix();

        instance.beginText();
        instance.setTextMatrix(matrix);
        instance.endText();
        instance.close();

        String expectedOutput = "1 0 0 1 0 0 Tm\n";
        Assertions.assertEquals(expectedOutput, outputStream.toString(StandardCharsets.US_ASCII));
        _doc_instance.close();
    }
}