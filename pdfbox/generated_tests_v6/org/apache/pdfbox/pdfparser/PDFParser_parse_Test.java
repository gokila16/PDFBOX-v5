package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDFParser_parse_Test {

    @Test
    public void parseValidPdfDocument() throws IOException, URISyntaxException {
        InputStream inputStream = getClass().getClassLoader().getResource("valid-document.pdf").openStream();
        boolean lenient = false;
        PDDocument pdDocument = Loader.loadPDF(inputStream, (String) null);
        Assertions.assertNotNull(pdDocument);
        float expectedVersion = 1.4f; // Set the expected version here
        Assertions.assertEquals(expectedVersion, pdDocument.getVersion());
    }

    @Test
    public void parseInvalidPdfDocument() throws IOException, URISyntaxException {
        InputStream inputStream = getClass().getClassLoader().getResource("invalid-document.pdf").openStream();
        boolean lenient = false;
        Assertions.assertThrows(IOException.class, () -> Loader.loadPDF(inputStream, (String) null));
    }

    @Test
    public void parseWithInvalidPassword() throws IOException, URISyntaxException {
        InputStream inputStream = getClass().getClassLoader().getResource("encrypted-document.pdf").openStream();
        String password = "wrongPassword";
        boolean lenient = false;
        Assertions.assertThrows(InvalidPasswordException.class, () -> Loader.loadPDF(inputStream, password));
    }
}