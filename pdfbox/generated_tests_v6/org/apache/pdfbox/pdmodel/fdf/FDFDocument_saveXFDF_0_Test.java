package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;

public class FDFDocument_saveXFDF_0_Test {

    @Test
    public void saveXFDF_validFile_savesDocument() throws URISyntaxException, IOException {
        FDFDocument instance = new FDFDocument();
        File fileName = new File(getClass().getClassLoader().getResource("cweb.pdf").toURI());
        instance.saveXFDF(fileName);
        Assertions.assertTrue(fileName.exists(), "The file should exist after saving.");
    }

    @Test
    public void saveXFDF_emptyFile_throwsIOException() throws IOException {
        FDFDocument instance = new FDFDocument();
        File fileName = File.createTempFile("empty", ".fdf");
        fileName.deleteOnExit(); // Ensure the temp file is deleted after the test
        Assertions.assertThrows(IOException.class, () -> instance.saveXFDF(fileName), "Expected IOException when saving to an empty file.");
    }

    @Test
    public void saveXFDF_nullFile_throwsNullPointerException() {
        FDFDocument instance = new FDFDocument();
        Assertions.assertThrows(NullPointerException.class, () -> instance.saveXFDF((File) null), "Expected NullPointerException when fileName is null.");
    }
}