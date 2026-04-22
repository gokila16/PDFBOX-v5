package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFStreamParser_parse_Test {

    @Test
    public void happyPathParseTest() throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PDContentStream contentStream = new PDContentStream((InputStream) getClass().getClassLoader().getResourceAsStream("validInputStream.pdf"));
        PDFStreamParser parser = new PDFStreamParser(contentStream);
        List<Object> tokens = parser.parse();
        Assertions.assertNotNull(tokens);
        Assertions.assertFalse(tokens.isEmpty());
    }

    @Test
    public void emptyStreamParseTest() throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PDContentStream contentStream = new PDContentStream((InputStream) getClass().getClassLoader().getResourceAsStream("emptyInputStream.pdf"));
        PDFStreamParser parser = new PDFStreamParser(contentStream);
        List<Object> tokens = parser.parse();
        Assertions.assertNotNull(tokens);
        Assertions.assertTrue(tokens.isEmpty());
    }

    @Test
    public void ioExceptionOnParseTest() throws IOException {
        PDContentStream contentStream = new PDContentStream((InputStream) getClass().getClassLoader().getResourceAsStream("badInputStream.pdf"));
        PDFStreamParser parser = new PDFStreamParser(contentStream);
        Assertions.assertThrows(IOException.class, () -> parser.parse());
    }
}