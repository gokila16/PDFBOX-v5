package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

// This test class assumes the existence of the FDFDocument class in the classpath
// with a public no-argument constructor and the public void saveXFDF(Writer output) throws IOException method.
// The setup code from the plan has been interpreted to use valid Java syntax for stream creation,
// as some parts (e.g., File.of, FileOutputStream.of, Writer.of) are not standard Java methods.
public class FDFDocument_saveXFDF_1_Test {

    @TempDir
    Path tempDir; // JUnit 5 provides a temporary directory for tests

    @Test
    void saveXFDF_writesContentAndClosesStream() throws IOException {
        // Setup
        FDFDocument instance = new FDFDocument();
        Path tempFile = tempDir.resolve("temp.xfdf"); // Resolve file within the temporary directory
        File file = tempFile.toFile(); // Convert Path to File for FileOutputStream constructor

        FileOutputStream fileOutputStream = new FileOutputStream(file);
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
        BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);

        // Method calls
        instance.saveXFDF(bufferedWriter);

        // Assertions
        Assertions.assertTrue(Files.exists(tempFile));
        Assertions.assertTrue(Files.size(tempFile) > 0);
        // Implicitly verifies stream closure as content is flushed and available.
        // No explicit assertion for closure is possible without mocking, which is disallowed by hard rules.
    }

    @Test
    void saveXFDF_throwsIOExceptionWhenWriteFails() throws IOException {
        // Setup
        FDFDocument instance = new FDFDocument();
        Path tempFile = tempDir.resolve("temp.xfdf"); // Resolve file within the temporary directory
        File file = tempFile.toFile(); // Convert Path to File for FileOutputStream constructor

        FileOutputStream fileOutputStream = new FileOutputStream(file);
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
        BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
        
        // Close the underlying stream to simulate write failure before saveXFDF is called
        fileOutputStream.close(); 

        // Method calls and Assertions
        Assertions.assertThrows(IOException.class, () -> instance.saveXFDF(bufferedWriter));
        // The finally block's output.close() is implicitly covered as it will be called even if writeXML throws.
        // No explicit assertion for closure is possible without mocking, which is disallowed by hard rules.
    }

    @Test
    void saveXFDF_throwsNullPointerExceptionForNullOutput() {
        // Setup
        FDFDocument instance = new FDFDocument();

        // Method calls and Assertions
        // Cast null to Writer to match the method signature and avoid ambiguity with overloaded methods
        Assertions.assertThrows(NullPointerException.class, () -> instance.saveXFDF((Writer) null));
    }
}