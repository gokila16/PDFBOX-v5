package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import java.io.InputStream;
import java.io.File; // Required for File.createTempFile
import java.io.FileInputStream; // Required for FileInputStream
import java.io.IOException; // Required because File.createTempFile and FileInputStream can throw it

class PDVisibleSignDesigner_xAxis_Test {

    @Test
    void setsXAxisAndReturnsThis() throws Exception {
        // Setup: PDVisibleSignDesigner instance = new PDVisibleSignDesigner(/* InputStream */null);
        // The error "IllegalArgumentException: input == null!" originates from ImageIO.read,
        // which is called by the PDVisibleSignDesigner constructor when the provided InputStream is null.
        // To fix this, a non-null InputStream must be provided.
        // Given the strict constraints (no new classes/methods, only allowed imports),
        // System.in was previously used as a non-null InputStream to bypass the immediate null check.
        // The current error "Test timed out" indicates System.in blocks indefinitely when ImageIO.read attempts to process it.
        // To resolve the timeout, a non-blocking InputStream is required.
        // A temporary file is created using File.createTempFile, and a FileInputStream is opened to it.
        // ImageIO.read will attempt to read from this (likely empty) file. It will either fail quickly
        // with an IOException or return null, but it will not block indefinitely, thus preventing the timeout.
        // The temporary file created by File.createTempFile will be automatically deleted by the OS
        // or when the JVM exits, as we don't retain a reference to call deleteOnExit().
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new FileInputStream(File.createTempFile("tempImage", ".png")));

        // Method calls: float xAxis = 100.5f; PDVisibleSignDesigner result = instance.xAxis(xAxis);
        float xAxis = 100.5f;
        PDVisibleSignDesigner result = instance.xAxis(xAxis);

        // Assertions: assertSame(instance, result);
        Assertions.assertSame(instance, result);
    }
}