package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDPage_getContents_Test {

    @Test
    public void testGetContentsWithValidContentStream() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        PDDocument document = PDDocument.load(file);
        PDPage page = document.getPage(0);
        InputStream inputStream = page.getContents();
        Assertions.assertNotNull(inputStream);
        document.close();
    }

    @Test
    public void testGetContentsWithNoContentStream() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("input/rendering/test-landscape2.pdf").toURI());
        PDDocument document = PDDocument.load(file);
        PDPage page = document.getPage(0);
        InputStream inputStream = page.getContents();
        Assertions.assertEquals(0, inputStream.available());
        document.close();
    }

    @Test
    public void testGetContentsThrowsIOException() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/filter/PDFBOX-1977.bin").toURI());
        PDDocument document = PDDocument.load(file);
        PDPage page = document.getPage(0);
        Assertions.assertThrows(IOException.class, () -> page.getContents());
        document.close();
    }
}