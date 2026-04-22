package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDStream_createInputStream_Test {

    @Test
    public void testCreateInputStream_WithStopFilters() throws IOException {
        // Arrange
        PDDocument document = new PDDocument(); // Create a new PDDocument
        COSStream cosStream = new COSStream(); // Create a new COSStream
        PDStream pdStream = new PDStream(cosStream); // Create PDStream with COSStream
        List<String> stopFilters = Collections.singletonList("flate");
        
        // Act
        InputStream resultStream = pdStream.createInputStream(stopFilters);
        
        // Assert
        assertNotNull(resultStream, "The resulting InputStream should not be null.");
        
        document.close(); // Close the document to avoid resource leaks
    }

    @Test
    public void testCreateInputStream_WithoutStopFilters() throws IOException {
        // Arrange
        PDDocument document = new PDDocument(); // Create a new PDDocument
        COSStream cosStream = new COSStream(); // Create a new COSStream
        PDStream pdStream = new PDStream(cosStream); // Create PDStream with COSStream
        List<String> stopFilters = Collections.singletonList("none");
        
        // Act
        InputStream resultStream = pdStream.createInputStream(stopFilters);
        
        // Assert
        assertNotNull(resultStream, "The resulting InputStream should not be null.");
        
        document.close(); // Close the document to avoid resource leaks
    }

    @Test
    public void testCreateInputStream_WithEmptyStopFilters() throws IOException {
        // Arrange
        PDDocument document = new PDDocument(); // Create a new PDDocument
        COSStream cosStream = new COSStream(); // Create a new COSStream
        PDStream pdStream = new PDStream(cosStream); // Create PDStream with COSStream
        List<String> stopFilters = Collections.emptyList();
        
        // Act
        InputStream resultStream = pdStream.createInputStream(stopFilters);
        
        // Assert
        assertNotNull(resultStream, "The resulting InputStream should not be null.");
        
        document.close(); // Close the document to avoid resource leaks
    }
}