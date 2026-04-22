package org.apache.pdfbox.pdmodel.font;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_readCode_Test {

    @Test
    public void readCode_happyPath() throws IOException, URISyntaxException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        InputStream in = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        int result = instance.readCode(in);
        int expectedCode = 0; // Replace with the actual expected code
        Assertions.assertEquals(expectedCode, result);
    }

    @Test
    public void readCode_cmapNull() throws IOException, URISyntaxException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        InputStream in = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        Assertions.assertThrows(IOException.class, () -> instance.readCode(in));
    }

    @Test
    public void readCode_emptyInputStream() throws IOException, URISyntaxException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        InputStream in = new ByteArrayInputStream(new byte[0]); // Empty InputStream
        Assertions.assertThrows(IOException.class, () -> instance.readCode(in));
    }
}