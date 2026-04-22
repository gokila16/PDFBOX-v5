package org.apache.pdfbox;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Loader_loadFDF_1_Test {

    @Test
    void loadFDF_validFDFWithCatalog() throws IOException {
        InputStream input = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/withcatalog.fdf");
        FDFDocument result = Loader.loadFDF(input);
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getCatalog());
    }

    @Test
    void loadFDF_validFDFNoCatalog() throws IOException {
        InputStream input = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/nocatalog.fdf");
        FDFDocument result = Loader.loadFDF(input);
        Assertions.assertNotNull(result);
        Assertions.assertNull(result.getCatalog());
    }

    @Test
    void loadFDF_nullInputStreamThrowsNPE() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadFDF((InputStream) null));
    }

    @Test
    void loadFDF_emptyInputStreamThrowsIOException() throws Exception {
        InputStream input = new ByteArrayInputStream(new byte[0]);
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
    }

    @Test
    void loadFDF_nonFDFContentThrowsIOException() throws Exception {
        InputStream input = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
    }

    @Test
    void loadFDF_closedInputStreamThrowsIOException() throws Exception {
        ByteArrayInputStream closedInputStream = new ByteArrayInputStream("some data".getBytes());
        closedInputStream.close();
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(closedInputStream));
    }
}