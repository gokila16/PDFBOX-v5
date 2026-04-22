package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;

public class PDAbstractContentStream_beginMarkedContent_0_Test {

    @Test
    void beginMarkedContent_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // Replaced COSName.getPDFName with a static COSName constant to avoid hallucinated method
        COSName tag = COSName.CONTENTS; 

        instance.beginMarkedContent(tag);
        instance.close();

        COSStream contentStream = _page_instance.getContentStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        contentStream.createInputStream().transferTo(baos);
        String actualContent = baos.toString(StandardCharsets.US_ASCII);

        // Adjusted expected content to match the COSName constant used
        Assertions.assertEquals("/Contents BMC\n", actualContent);
        _doc_instance.close();
    }

    @Test
    void beginMarkedContent_throwsIOExceptionWhenStreamClosed() {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // Replaced COSName.getPDFName with a static COSName constant to avoid hallucinated method
        COSName tag = COSName.CONTENTS; 
        
        try {
            _doc_instance.close();
        } catch (IOException e) {
            // This close might throw an exception, but the test is about the subsequent write.
            // For this specific test, we expect the write to fail after close.
            // If close itself fails, it's not the primary focus of this test.
        }

        Assertions.assertThrows(IOException.class, () -> instance.beginMarkedContent(tag));
    }
}