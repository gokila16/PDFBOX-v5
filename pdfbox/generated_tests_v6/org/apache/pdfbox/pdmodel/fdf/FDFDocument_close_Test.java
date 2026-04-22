package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.io.IOUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class FDFDocument_close_Test {

    private static final Log LOG = LogFactory.getLog(FDFDocument_close_Test.class);

    @Test
    public void closeHappyPath() throws IOException {
        COSDocument document = new COSDocument();
        FDFDocument instance = new FDFDocument(document); // Assuming FDFDocument has a constructor that takes COSDocument
        Assertions.assertDoesNotThrow(() -> instance.close());
        document.close();
    }

    @Test
    public void closeAlreadyClosedDocument() throws IOException {
        COSDocument document = new COSDocument();
        document.close();
        FDFDocument instance = new FDFDocument(document); // Assuming FDFDocument has a constructor that takes COSDocument
        Assertions.assertDoesNotThrow(() -> instance.close());
    }

    @Test
    public void closeThrowsIOException() throws IOException {
        COSDocument document = new COSDocument();
        FDFDocument instance = new FDFDocument(document); // Assuming FDFDocument has a constructor that takes COSDocument
        
        // Simulate an error condition by closing the document before calling close
        document.close();
        
        Assertions.assertThrows(IOException.class, () -> instance.close());
    }
}