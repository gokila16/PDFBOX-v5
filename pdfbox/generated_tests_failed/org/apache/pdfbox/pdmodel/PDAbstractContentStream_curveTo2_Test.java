package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.util.NumberFormatUtil;

public class PDAbstractContentStream_curveTo2_Test {

    @Test
    @DisplayName("curveTo2_inTextMode_throwsIllegalStateException")
    void curveTo2_inTextMode_throwsIllegalStateException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x2 = 10.0f;
        float y2 = 20.0f;
        float x3 = 30.0f;
        float y3 = 40.0f;

        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo2(x2, y2, x3, y3));
        instance.endText(); // Ensure endText is called for proper state management, even if exception occurs
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("curveTo2_normalExecution_writesCorrectOperators")
    void curveTo2_normalExecution_writesCorrectOperators() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x2 = 10.123f;
        float y2 = 20.456f;
        float x3 = 30.789f;
        float y3 = 40.012f;
        // Fix: NumberFormatUtil does not have a format(float) method. Cast to double to use format(double).
        String expectedX2 = NumberFormatUtil.format((double)x2);
        String expectedY2 = NumberFormatUtil.format((double)y2);
        String expectedX3 = NumberFormatUtil.format((double)x3);
        String expectedY3 = NumberFormatUtil.format((double)y3);
        // The error indicates OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT is already a String,
        // so .getName() is not needed. This suggests an older PDFBox version or different OperatorName structure.
        String expectedContent = expectedX2 + " " + expectedY2 + " " + expectedX3 + " " + expectedY3 + " " + OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT + "\n";

        instance.curveTo2(x2, y2, x3, y3);
        instance.close();
        // Fix: PDPage.getStream() does not exist. Use PDPage.getContents() which returns a PDStream.
        PDStream contentStream = _page_instance.getContents();
        InputStream is = contentStream.createInputStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // InputStream.transferTo was added in Java 9. For older versions, a manual copy loop is needed.
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = is.read(buffer)) != -1) {
            baos.write(buffer, 0, bytesRead);
        }
        // ByteArrayOutputStream.toString(Charset) was added in Java 10.
        // For older versions, toString(String charsetName) is available.
        String actualContent = baos.toString(StandardCharsets.US_ASCII.name());
        is.close();
        _doc_instance.close();

        Assertions.assertEquals(expectedContent, actualContent);
    }

    @Test
    @DisplayName("curveTo2_afterClose_throwsIOException")
    void curveTo2_afterClose_throwsIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x2 = 10.0f;
        float y2 = 20.0f;
        float x3 = 30.0f;
        float y3 = 40.0f;

        instance.close();
        Assertions.assertThrows(IOException.class, () -> instance.curveTo2(x2, y2, x3, y3));
        _doc_instance.close();
    }
}