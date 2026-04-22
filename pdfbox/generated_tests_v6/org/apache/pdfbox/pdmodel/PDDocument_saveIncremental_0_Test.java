package org.apache.pdfbox.pdmodel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdfwriter.COSWriter;

public class PDDocument_saveIncremental_0_Test {

    private PDDocument instance = new PDDocument(); // Assuming PDDocument is the class containing the method

    @Test
    public void saveIncremental_validPdfFile() throws IOException {
        File inputFile = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").getFile());
        File outputFile = new File("output/FC60_Times_incremental.pdf");
        OutputStream outputStream = new FileOutputStream(outputFile);
        instance.saveIncremental(outputStream);
        Assertions.assertTrue(outputFile.exists(), "Output file should exist after saving.");
    }

    @Test
    public void saveIncremental_nullOutputStream() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.saveIncremental((OutputStream) null));
    }

    @Test
    public void saveIncremental_documentNotLoaded() throws IOException {
        Assertions.assertThrows(IllegalStateException.class, () -> instance.saveIncremental(new FileOutputStream("output/test.pdf")));
    }
}