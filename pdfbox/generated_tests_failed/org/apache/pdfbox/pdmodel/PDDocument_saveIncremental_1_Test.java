package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Set;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_saveIncremental_1_Test { // Renamed class as per constraint

    @Test
    void saveIncrementalThrowsIllegalStateExceptionWhenDocumentNotLoaded() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        OutputStream output = new ByteArrayOutputStream();
        Set<COSDictionary> objectsToWrite = new HashSet<>();

        // Method calls:
        // The method call is embedded within the assertThrows lambda.

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> document.saveIncremental(output, objectsToWrite));

        // No need to close document as it was created in memory and not loaded from a file.
        // ByteArrayOutputStream does not require explicit closing in this context.
    }

    @Test
    void saveIncrementalSuccessfullyWritesWhenDocumentLoaded() throws IOException { // Removed URISyntaxException
        PDDocument document = null;
        InputStream pdfStream = null; // Declare InputStream
        try {
            // Setup:
            ClassLoader classLoader = getClass().getClassLoader(); // Adhere to no chaining
            pdfStream = classLoader.getResourceAsStream("input/hello3.pdf"); // Adhere to no chaining
            document = PDDocument.load(pdfStream, (String) null); // Corrected method call: PDDocument.load(InputStream) not found, using PDDocument.load(InputStream, String) with null password.
            OutputStream output = new ByteArrayOutputStream();
            Set<COSDictionary> objectsToWrite = new HashSet<>();
            COSDictionary cosDictionary = new COSDictionary();
            objectsToWrite.add(cosDictionary);

            // Method calls:
            // The method call is embedded within the assertDoesNotThrow lambda.

            // Assertions:
            Assertions.assertDoesNotThrow(() -> document.saveIncremental(output, objectsToWrite));
            Assertions.assertTrue(((ByteArrayOutputStream) output).size() > 0, "Output stream should contain data after incremental save");
        } finally {
            if (document != null) {
                document.close();
            }
            // pdfStream is closed by document.close()
        }
    }

    @Test
    void saveIncrementalWithEmptyObjectsToWrite() throws IOException { // Removed URISyntaxException
        PDDocument document = null;
        InputStream pdfStream = null; // Declare InputStream
        try {
            // Setup:
            ClassLoader classLoader = getClass().getClassLoader(); // Adhere to no chaining
            pdfStream = classLoader.getResourceAsStream("input/hello3.pdf"); // Adhere to no chaining
            document = PDDocument.load(pdfStream, (String) null); // Corrected method call: PDDocument.load(InputStream) not found, using PDDocument.load(InputStream, String) with null password.
            OutputStream output = new ByteArrayOutputStream();
            Set<COSDictionary> objectsToWrite = new HashSet<>(); // Empty set

            // Method calls:
            // The method call is embedded within the assertDoesNotThrow lambda.

            // Assertions:
            Assertions.assertDoesNotThrow(() -> document.saveIncremental(output, objectsToWrite));
            Assertions.assertTrue(((ByteArrayOutputStream) output).size() > 0, "Output stream should contain data even with an empty objectsToWrite set");
        } finally {
            if (document != null) {
                document.close();
            }
            // pdfStream is closed by document.close()
        }
    }

    @Test
    void saveIncrementalThrowsIOExceptionWhenOutputStreamFails() throws IOException { // Removed URISyntaxException
        PDDocument document = null;
        InputStream pdfStream = null; // Declare InputStream
        try {
            // Setup:
            ClassLoader classLoader = getClass().getClassLoader(); // Adhere to no chaining
            pdfStream = classLoader.getResourceAsStream("input/hello3.pdf"); // Adhere to no chaining
            document = PDDocument.load(pdfStream, (String) null); // Corrected method call: PDDocument.load(InputStream) not found, using PDDocument.load(InputStream, String) with null password.
            class BrokenOutputStream extends OutputStream {
                @Override
                public void write(int b) throws IOException {
                    throw new IOException("Simulated write error");
                }
                @Override
                public void close() throws IOException {
                    // Do nothing or throw a different error if needed for specific close testing
                }
            }
            OutputStream output = new BrokenOutputStream();
            Set<COSDictionary> objectsToWrite = new HashSet<>();
            COSDictionary cosDictionary = new COSDictionary();
            objectsToWrite.add(cosDictionary);

            // Method calls:
            // The method call is embedded within the assertThrows lambda.

            // Assertions:
            Assertions.assertThrows(IOException.class, () -> document.saveIncremental(output, objectsToWrite));
        } finally {
            if (document != null) {
                document.close();
            }
            // pdfStream is closed by document.close()
        }
    }
}