package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters;

public class PDDocument_save_0_Test { // Class name corrected as per constraint 1

    private PDDocument document;
    private File outputFile;

    /**
     * Helper method to load a PDDocument from a test resource.
     * @param resourcePath The path to the resource file.
     * @return A loaded PDDocument.
     * @throws IOException If the document cannot be loaded.
     * @throws URISyntaxException If the resource path is invalid.
     */
    private PDDocument loadDocument(String resourcePath) throws IOException, URISyntaxException {
        // The error "cannot find symbol method load(java.lang.String)" indicates that PDDocument.load()
        // does not accept a String argument. It typically expects a File object.
        // The previous code was calling .getAbsolutePath() which returns a String.
        // The fix is to pass the File object directly to PDDocument.load().
        return PDDocument.load(new File(getClass().getClassLoader().getResource(resourcePath).toURI()));
    }

    @AfterEach
    void tearDown() throws IOException {
        if (document != null) {
            document.close();
            document = null;
        }
        // Only delete if outputFile was actually created and exists.
        // For throwsIOExceptionWhenFileOutputStreamFails, outputFile might point to a non-existent path.
        if (outputFile != null && outputFile.exists()) {
            outputFile.delete();
            outputFile = null;
        }
    }

    @Test
    void saveToNewFileSuccessfully() throws IOException, URISyntaxException {
        // Setup
        PDDocument document = loadDocument("input/hello3.pdf");
        File outputFile = File.createTempFile("test", ".pdf");
        // File.createTempFile creates an empty file.
        // For Branch 1 (false), the condition `file.exists() && file.length() > 0` must be false.
        // Since file.length() is 0 for a newly created temp file, the condition `true && false` is false,
        // correctly covering Branch 1 (skipped LOG.warn).
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;

        // Assign to class fields for cleanup
        this.document = document;
        this.outputFile = outputFile;

        // Method calls
        document.save(outputFile, compressParameters);

        // Assertions
        Assertions.assertTrue(outputFile.exists());
        Assertions.assertTrue(outputFile.length() > 0);
    }

    @Test
    void saveToExistingEmptyFileSuccessfully() throws IOException, URISyntaxException {
        // Setup
        PDDocument document = loadDocument("input/hello3.pdf");
        File outputFile = File.createTempFile("test", ".pdf"); // This creates an existing but empty file
        // For Branch 1 (false), the condition `file.exists() && file.length() > 0` must be false.
        // Since file.length() is 0 for an empty file, the condition `true && false` is false,
        // correctly covering Branch 1 (skipped LOG.warn).
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;

        // Assign to class fields for cleanup
        this.document = document;
        this.outputFile = outputFile;

        // Method calls
        document.save(outputFile, compressParameters);

        // Assertions
        Assertions.assertTrue(outputFile.exists());
        Assertions.assertTrue(outputFile.length() > 0);
    }

    @Test
    void saveToExistingNonEmptyFileSuccessfullyAndTriggersWarning() throws IOException, URISyntaxException {
        // Setup
        PDDocument document = loadDocument("input/hello3.pdf");
        File outputFile = File.createTempFile("test", ".pdf");
        FileOutputStream fos = new FileOutputStream(outputFile);
        fos.write("dummy content".getBytes());
        fos.close(); // Ensure content is written and stream is closed
        // Now outputFile exists and has length > 0, so `file.exists() && file.length() > 0` will be true,
        // covering Branch 1 (true) and Branch 2 (warning logged).
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;

        // Assign to class fields for cleanup
        this.document = document;
        this.outputFile = outputFile;

        // Method calls
        document.save(outputFile, compressParameters);

        // Assertions
        Assertions.assertTrue(outputFile.exists());
        Assertions.assertTrue(outputFile.length() > 0);
    }

    @Test
    void throwsIOExceptionWhenFileOutputStreamFails() throws IOException, URISyntaxException {
        // Setup
        PDDocument document = loadDocument("input/hello3.pdf");
        // Create a File object pointing to an invalid/unwritable path.
        // This path is unlikely to exist or be writable, causing FileOutputStream to fail.
        File invalidFile = new File("/nonexistent/directory/unwritable.pdf");
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;

        // Assign document to class field for cleanup
        this.document = document;
        // Assign invalidFile to outputFile for potential cleanup, though it won't exist.
        this.outputFile = invalidFile;

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> document.save(invalidFile, compressParameters));

        // Assertions
        Assertions.assertFalse(invalidFile.exists());
    }
}