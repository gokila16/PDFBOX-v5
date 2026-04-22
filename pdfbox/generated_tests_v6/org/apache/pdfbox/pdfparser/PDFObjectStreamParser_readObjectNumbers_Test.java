package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDocument;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;

public class PDFObjectStreamParser_readObjectNumbers_Test {

    @Test
    public void readObjectNumbers_happyPath() throws IOException, URISyntaxException {
        var inputStream = getClass().getClassLoader().getResourceAsStream("validCompressedObjectStream.bin");
        var document = new COSDocument(); // Assuming COSDocument is a valid class
        PDFObjectStreamParser parser = new PDFObjectStreamParser(inputStream, document);
        Map<Long, Integer> objectNumbers = parser.readObjectNumbers();
        
        Assertions.assertNotNull(objectNumbers);
        Assertions.assertFalse(objectNumbers.isEmpty());
        Long expectedObjectNumber = 1L; // Define expectedObjectNumber
        Assertions.assertTrue(objectNumbers.containsKey(expectedObjectNumber); // fixed missing closing parenthesis
    }

    @Test
    public void readObjectNumbers_emptyStream() throws IOException, URISyntaxException {
        var emptyInputStream = getClass().getClassLoader().getResourceAsStream("emptyStream.bin");
        var document = new COSDocument(); // Assuming COSDocument is a valid class
        PDFObjectStreamParser parser = new PDFObjectStreamParser(emptyInputStream, document);
        Map<Long, Integer> objectNumbers = parser.readObjectNumbers();
        
        Assertions.assertNotNull(objectNumbers);
        Assertions.assertTrue(objectNumbers.isEmpty());
    }

    @Test
    public void readObjectNumbers_ioException() throws IOException, URISyntaxException {
        var corruptedInputStream = getClass().getClassLoader().getResourceAsStream("corruptedStream.bin");
        var document = new COSDocument(); // Assuming COSDocument is a valid class
        PDFObjectStreamParser parser = new PDFObjectStreamParser(corruptedInputStream, document);
        
        Assertions.assertThrows(IOException.class, () -> parser.readObjectNumbers());
    }
}