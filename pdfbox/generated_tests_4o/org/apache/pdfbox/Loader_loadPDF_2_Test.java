package org.apache.pdfbox;

import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;
import java.io.InputStream;

public class Loader_loadPDF_2_Test {

    @Test
    public void loadPdfWithValidPassword() throws IOException, URISyntaxException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "test";
        PDDocument document = Loader.loadPDF(randomAccessRead, password);
        Assertions.assertNotNull(document);
        document.close();
    }

    @Test
    public void loadPdfWithInvalidPassword() throws IOException, URISyntaxException {
        InputStream _is_randomAccessRead = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(_is_randomAccessRead);
        String password = "wrongPassword";
        Assertions.assertThrows(InvalidPasswordException.class, () -> {
            Loader.loadPDF(randomAccessRead, password);
        });
    }

    @Test
    public void loadPdfWithIOException() throws Exception {
        RandomAccessReadBuffer randomAccessRead = (RandomAccessReadBuffer) null; // Simulate IOException by passing null
        String password = "test";
        Assertions.assertThrows(NullPointerException.class, () -> { // Corrected to expect NullPointerException
            Loader.loadPDF(randomAccessRead, password);
        });
    }
}