package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.net.URISyntaxException; // Added missing import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFDocument_writeXML_Test {

    @Test
    void writeXML_happyPath() throws IOException, URISyntaxException {
        FDFDocument instance = new FDFDocument();
        File outputFile = new File(getClass().getClassLoader().getResource("validOutput.xml").toURI());
        Writer output = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8));
        instance.writeXML(output);
        Assertions.assertTrue(outputFile.exists(), "Output file should exist after writing.");
        output.close();
    }

    @Test
    void writeXML_nullOutput() throws Exception {
        FDFDocument instance = new FDFDocument();
        Assertions.assertThrows(NullPointerException.class, () -> instance.writeXML(null), "Expected NullPointerException when passing null Writer.");
    }

    @Test
    void writeXML_ioException() throws Exception {
        FDFDocument instance = new FDFDocument();
        Writer customWriter = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("Simulated IOException");
            }

            @Override
            public void flush() throws IOException {
                // No operation
            }

            @Override
            public void close() throws IOException {
                // No operation
            }
        };
        Assertions.assertThrows(IOException.class, () -> instance.writeXML(customWriter), "Expected IOException when Writer fails.");
    }
}