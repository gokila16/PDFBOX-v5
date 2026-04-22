package org.apache.pdfbox.pdmodel.fdf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;

class FDFDocument_save_1_Test {

    @Test
    void saveValidFDFDocumentToOutputStream() throws IOException, URISyntaxException {
        FDFDocument instance = new FDFDocument();
        File outputFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdfparser/nocatalog.fdf").toURI());
        OutputStream outputStream = new FileOutputStream(outputFile);
        instance.save(outputStream);
        Assertions.assertTrue(outputFile.exists(), "Output file should exist after saving.");
    }

    @Test
    void saveNullOutputStream() throws Exception {
        FDFDocument instance = new FDFDocument();
        Assertions.assertThrows(NullPointerException.class, () -> instance.save((OutputStream) null), "Expected NullPointerException when saving to null output stream.");
    }

    @Test
    void saveCorruptFDFDocument() throws IOException, URISyntaxException {
        FDFDocument instance = new FDFDocument();
        File corruptFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdfparser/withcatalog.fdf").toURI());
        OutputStream outputStream = new FileOutputStream(corruptFile);
        Assertions.assertThrows(IOException.class, () -> {
            instance.save(outputStream);
            outputStream.close(); // Ensure the stream is closed after the operation
        }, "Expected IOException when saving a corrupt FDF document.");
    }
}