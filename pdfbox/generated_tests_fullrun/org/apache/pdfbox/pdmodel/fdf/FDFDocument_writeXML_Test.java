package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDocument_writeXML_Test {

    // Assuming FDFDocument class exists in the same package or is otherwise accessible.
    // For the purpose of this test, we'll use a placeholder if it's not provided,
    // but the hard rules state "Do NOT recreate or redefine any production class."
    // So, we assume FDFDocument is available.
    // If FDFDocument were not available, this code would not compile.

    @Test
    void writeXML_success() throws IOException {
        // Setup:
        FDFDocument instance = new FDFDocument();
        StringWriter stringWriter = new StringWriter();
        Writer output = new BufferedWriter(stringWriter);

        // Method calls:
        instance.writeXML(output);
        output.close();

        // Assertions:
        String expectedXml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<xfdf xmlns=\"http://ns.adobe.com/xfdf/\" xml:space=\"preserve\">\n</xfdf>\n";
        Assertions.assertEquals(expectedXml, stringWriter.toString());
    }

    @Test
    void writeXML_nullOutput_throwsNullPointerException() {
        // Setup:
        FDFDocument instance = new FDFDocument();
        Writer output = null;

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.writeXML(output));
    }

    @Test
    void writeXML_closedWriter_throwsIOException() {
        // Setup:
        FDFDocument instance = new FDFDocument();
        StringWriter stringWriter = new StringWriter();
        BufferedWriter output = new BufferedWriter(stringWriter);
        try {
            output.close();
        } catch (IOException e) {
            // This should not happen with StringWriter, but handle if it does.
            // For the purpose of the test, we assume close() succeeds or throws.
            // The important part is that output is closed.
        }

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.writeXML(output));
    }
}