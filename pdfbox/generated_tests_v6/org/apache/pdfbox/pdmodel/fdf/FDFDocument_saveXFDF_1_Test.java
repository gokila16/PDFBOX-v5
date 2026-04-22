package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;
import java.net.URL;

public class FDFDocument_saveXFDF_1_Test {

    @Test
    public void saveXFDF_happyPath() throws IOException, URISyntaxException {
        URL resource = getClass().getClassLoader().getResource("validOutput.xfdf");
        Assertions.assertNotNull(resource, "Resource 'validOutput.xfdf' should exist.");
        File outputFile = new File(resource.toURI());
        Writer output = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8));
        FDFDocument instance = new FDFDocument();
        instance.saveXFDF(output);
        Assertions.assertTrue(outputFile.exists(), "Output file should exist after saving.");
        Assertions.assertTrue(outputFile.length() > 0, "Output file should not be empty after saving.");
    }

    @Test
    public void saveXFDF_nullOutput() throws Exception {
        FDFDocument instance = new FDFDocument();
        Assertions.assertThrows(NullPointerException.class, () -> instance.saveXFDF((Writer) null), "Expected NullPointerException when passing null Writer.");
    }

    @Test
    public void saveXFDF_ioException() throws Exception {
        Writer output = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("Forced IOException for testing.");
            }
            @Override
            public void flush() throws IOException {}
            @Override
            public void close() throws IOException {}
        };
        FDFDocument instance = new FDFDocument();
        Assertions.assertThrows(IOException.class, () -> instance.saveXFDF(output), "Expected IOException when writing to output stream.");
    }
}