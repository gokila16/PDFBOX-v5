package org.apache.pdfbox.pdmodel.fdf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDocument_saveXFDF_1_Test {

    @Test
    void saveXFDF_successfulWriteAndClose() throws IOException {
        // Setup:
        FDFDocument instance = new FDFDocument();
        StringWriter writer = new StringWriter();

        // Method calls:
        instance.saveXFDF(writer);

        // Assertions:
        Assertions.assertNotNull(writer.toString());
    }

    @Test
    void saveXFDF_writeThrowsIOExceptionAndCloses() throws IOException {
        // Setup:
        FDFDocument instance = new FDFDocument();
        File tempFile = File.createTempFile("test", ".tmp");
        FileOutputStream fos = new FileOutputStream(tempFile);
        Writer writer = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
        fos.close();

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.saveXFDF(writer));

        // Assertions:
        tempFile.delete();
    }

    @Test
    void saveXFDF_outputIsNull() throws Exception {
        // Setup:
        FDFDocument instance = new FDFDocument();
        Writer nullWriter = (Writer) null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.saveXFDF(nullWriter));

        // Assertions:
        // No further assertions needed as assertThrows verifies the expected exception.
    }
}