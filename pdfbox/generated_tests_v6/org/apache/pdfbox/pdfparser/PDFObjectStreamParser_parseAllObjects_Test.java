package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFObjectStreamParser_parseAllObjects_Test {

    @Test
    public void parseAllObjects_happyPath() throws IOException {
        // Setup
        COSStream cosStream = (COSStream) getClass().getClassLoader().getResourceAsStream("valid_pdf_stream.pdf");
        COSDocument cosDocument = new COSDocument();
        PDFObjectStreamParser parser = new PDFObjectStreamParser(cosStream, cosDocument);
        
        // Method calls
        Map<COSObjectKey, COSBase> allStreamObjects = parser.parseAllObjects();
        
        // Assertions
        Assertions.assertNotNull(allStreamObjects);
        Assertions.assertFalse(allStreamObjects.isEmpty());
    }

    @Test
    public void parseAllObjects_emptyStream() throws IOException {
        // Setup
        COSStream emptyCosStream = (COSStream) getClass().getClassLoader().getResourceAsStream("empty_pdf_stream.pdf");
        COSDocument cosDocument = new COSDocument();
        PDFObjectStreamParser parser = new PDFObjectStreamParser(emptyCosStream, cosDocument);
        
        // Method calls
        Map<COSObjectKey, COSBase> allStreamObjects = parser.parseAllObjects();
        
        // Assertions
        Assertions.assertNotNull(allStreamObjects);
        Assertions.assertTrue(allStreamObjects.isEmpty());
    }

    @Test
    public void parseAllObjects_ioException() throws IOException {
        // Setup
        COSStream corruptedCosStream = (COSStream) getClass().getClassLoader().getResourceAsStream("corrupted_pdf_stream.pdf");
        COSDocument cosDocument = new COSDocument();
        PDFObjectStreamParser parser = new PDFObjectStreamParser(corruptedCosStream, cosDocument);
        
        // Assertions
        Assertions.assertThrows(IOException.class, () -> parser.parseAllObjects());
    }
}