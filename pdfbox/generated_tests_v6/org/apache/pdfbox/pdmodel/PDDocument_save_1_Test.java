package org.apache.pdfbox.pdmodel;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_save_1_Test {

    private PDDocument document = new PDDocument(); // Assuming PDDocument is the class under test

    @Test
    public void saveValidDocumentWithCompression() throws IOException, URISyntaxException {
        File outputFile = new File(getClass().getClassLoader().getResource("input/PDFBOX-3025.pdf").toURI());
        OutputStream outputStream = new BufferedOutputStream(new FileOutputStream(outputFile));
        CompressParameters compressParameters = new CompressParameters();
        document.save(outputStream, compressParameters);
        Assertions.assertTrue(outputFile.exists(), "Output file should exist after saving.");
    }

    @Test
    public void saveClosedDocumentThrowsIOException() throws IOException {
        document.close();
        OutputStream outputStream = new BufferedOutputStream(new FileOutputStream(new File("output.pdf")));
        CompressParameters compressParameters = new CompressParameters();
        Assertions.assertThrows(IOException.class, () -> document.save(outputStream, compressParameters), "Should throw IOException when saving a closed document.");
    }

    @Test
    public void saveWithNullOutputStreamThrowsNullPointerException() throws Exception {
        CompressParameters compressParameters = new CompressParameters();
        Assertions.assertThrows(NullPointerException.class, () -> document.save((OutputStream) null, compressParameters), "Should throw NullPointerException when output stream is null.");
    }
}