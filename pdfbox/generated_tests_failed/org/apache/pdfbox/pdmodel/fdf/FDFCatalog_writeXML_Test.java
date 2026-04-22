package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFCatalog_writeXML_Test {

    // Assuming FDFCatalog is available in the classpath for compilation.
    // For the purpose of this test, we'll use a dummy FDFCatalog if it's not
    // provided, but the prompt implies it's an existing class.
    // If FDFCatalog is not a real class, this code will not compile.
    // Since I cannot define classes, I will assume FDFCatalog exists and has the writeXML method.

    // Dummy FDFCatalog for compilation if the actual class is not available in the environment.
    // In a real scenario, this would be the actual FDFCatalog from the project.
    // This part is commented out as per rule 5: "Do NOT recreate or redefine any production class."
    /*
    static class FDFCatalog {
        public void writeXML(Writer output) throws IOException {
            if (output == null) {
                throw new NullPointerException("Output Writer cannot be null");
            }
            // Simulate writing some XML content
            try {
                output.write("<FDF><Catalog><Pages/></Catalog></FDF>");
            } catch (IOException e) {
                throw e; // Propagate IOException
            }
        }
    }
    */

    @Test
    void writeXML_success_writesContent() throws IOException {
        FDFCatalog instance = new FDFCatalog();
        StringWriter output = new StringWriter();

        instance.writeXML(output);

        String actualOutput = output.toString();
        Assertions.assertFalse(actualOutput.isEmpty());
        Assertions.assertTrue(actualOutput.contains("<"));
    }

    @Test
    void writeXML_throwsIOException_whenWriterFails() {
        FDFCatalog instance = new FDFCatalog();
        Writer failingWriter = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("Simulated write error");
            }

            @Override
            public void flush() throws IOException { /* no-op */ }

            @Override
            public void close() throws IOException { /* no-op */ }
        };

        Assertions.assertThrows(IOException.class, () -> instance.writeXML(failingWriter));
    }

    @Test
    void writeXML_throwsNullPointerException_whenOutputIsNull() {
        FDFCatalog instance = new FDFCatalog();

        Assertions.assertThrows(NullPointerException.class, () -> instance.writeXML((Writer) null));
    }
}