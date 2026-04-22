package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.IOUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDStream_toByteArray_Test {

    @Test
    public void happyPathToByteArray() throws IOException, URISyntaxException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("validInputFile.pdf");
        Assertions.assertNotNull(is);
        byte[] bytes = IOUtils.toByteArray(is);
        Assertions.assertNotNull(bytes);
        Assertions.assertTrue(bytes.length > 0);
    }

    @Test
    public void emptyStreamToByteArray() throws IOException, URISyntaxException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("emptyInputFile.pdf");
        Assertions.assertNotNull(is);
        byte[] bytes = IOUtils.toByteArray(is);
        Assertions.assertNotNull(bytes);
        Assertions.assertEquals(0, bytes.length);
    }

    @Test
    public void ioExceptionOnInvalidStream() throws IOException, URISyntaxException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("invalidInputFile.pdf");
        Assertions.assertThrows(IOException.class, () -> IOUtils.toByteArray((InputStream) null));
    }
}