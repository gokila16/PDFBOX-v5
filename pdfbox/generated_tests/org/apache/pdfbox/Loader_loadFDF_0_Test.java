package org.apache.pdfbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;

class Loader_loadFDF_0_Test {

    // Assuming Loader class exists and has the static method loadFDF
    // For compilation purposes, a dummy Loader class might be needed if not provided externally.
    // For this exercise, we assume Loader.loadFDF is available.

    @Test
    void loadFDF_validFileWithCatalog_returnsDocumentWithCatalog() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdfparser/withcatalog.fdf").toURI());
        FDFDocument result = Loader.loadFDF(file);
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getCatalog());
        result.close();
    }

    @Test
    void loadFDF_validFileNoCatalog_returnsDocumentNoCatalog() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdfparser/nocatalog.fdf").toURI());
        FDFDocument result = Loader.loadFDF(file);
        Assertions.assertNotNull(result);
        Assertions.assertNull(result.getCatalog());
        result.close();
    }

    @Test
    void loadFDF_nullFile_throwsNullPointerException() {
        File file = (File) null;
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadFDF(file));
    }

    @Test
    void loadFDF_nonExistentFile_throwsIOException() {
        File file = new File("nonExistentFile.fdf");
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(file));
    }

    @Test
    void loadFDF_directoryAsFile_throwsIOException() {
        File file = new File(System.getProperty("java.io.tmpdir"));
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(file));
    }

    @Test
    void loadFDF_emptyFile_throwsIOException() throws IOException {
        File tempFile = File.createTempFile("empty", ".fdf");
        tempFile.deleteOnExit();
        File file = tempFile;
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(file));
    }

    @Test
    void loadFDF_invalidFDFFile_throwsIOException() throws URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(file));
    }
}