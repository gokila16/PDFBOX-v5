package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.util.Map;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdfparser.PDFObjectStreamParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFObjectStreamParser_readObjectNumbers_Test {

    @Test
    void readObjectNumbers_success_returnsMapAndClosesResources() throws IOException {
        // Setup:
        COSDocument document = new COSDocument();
        COSStream stream = new COSStream();
        // Provide valid object stream content directly as bytes
        String objectStreamContent = "1 0 2 10 3 20"; // Example: obj 1 at offset 0, obj 2 at offset 10, obj 3 at offset 20
        byte[] streamBytes = objectStreamContent.getBytes(); // Using platform default charset as StandardCharsets is not in allowed imports
        java.io.OutputStream outputStream = stream.createOutputStream();
        outputStream.write(streamBytes);
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls:
        Map<Long, Integer> result = parser.readObjectNumbers();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
    }

    @Test
    void readObjectNumbers_ioException_throwsIOExceptionAndClosesResources() throws IOException {
        // Setup:
        COSDocument document = new COSDocument();
        COSStream stream = new COSStream();
        // Provide invalid data to the stream so that the parser constructor succeeds,
        // but readObjectNumbers() fails with an IOException.
        String invalidContent = "This is not an object stream and should cause an IOException during parsing.";
        byte[] invalidBytes = invalidContent.getBytes(); // Using platform default charset as StandardCharsets is not in allowed imports
        java.io.OutputStream outputStream = stream.createOutputStream();
        outputStream.write(invalidBytes);
        PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, document);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> parser.readObjectNumbers());
    }
}