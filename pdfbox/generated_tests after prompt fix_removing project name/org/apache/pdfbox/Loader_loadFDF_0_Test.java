package org.apache.pdfbox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;

class Loader_loadFDF_0_Test {

    @Test
    @DisplayName("loadValidFDFFileSuccessfully: Verifies that a valid FDF file can be loaded successfully, returning a non-null FDFDocument.")
    void loadValidFDFFileSuccessfully() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdfparser/withcatalog.fdf").toURI());
        FDFDocument document = Loader.loadFDF(file);
        document.close();
        Assertions.assertNotNull(document);
    }

    @Test
    @DisplayName("loadNonExistentFileThrowsIOException: Verifies that attempting to load a non-existent file throws an IOException.")
    void loadNonExistentFileThrowsIOException() throws Exception {
        File file = new File("nonexistent.fdf");
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(file));
    }

    @Test
    @DisplayName("loadCorruptFDFFileThrowsIOException: Verifies that attempting to load a file with invalid FDF content throws an IOException, covering cases where RandomAccessReadBufferedFile succeeds but FDFParser fails.")
    void loadCorruptFDFFileThrowsIOException() throws IOException {
        File tempFile = File.createTempFile("corrupt", ".fdf");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write("This is not an FDF file".getBytes());
        }
        tempFile.deleteOnExit();
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(tempFile));
    }
}