package org.apache.pdfbox.pdmodel.PDPageTree;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.LinkedList;
import java.util.Queue;

class PageIterator_next_Test {

    private PDPageTree.PageIterator pageIterator; // Adjusted to reference the nested class
    private Queue<COSDictionary> mockQueue;
    private PDDocument mockDocument;

    @BeforeEach
    void setUp() {
        mockQueue = new LinkedList<>();
        mockDocument = mock(PDDocument.class);
        pageIterator = new PDPageTree.PageIterator(mockQueue, mockDocument); // Adjusted to reference the nested class
    }

    @Test
    void testNext_ReturnsPDPage_WhenPagesAvailable() {
        // Arrange
        COSDictionary mockCOSDictionary = new COSDictionary();
        mockQueue.add(mockCOSDictionary);

        // Act
        PDPage resultPage = pageIterator.next();

        // Assert
        assertNotNull(resultPage, "Expected a non-null PDPage object.");
        assertEquals(mockCOSDictionary, resultPage.getCOSObject(), "The returned PDPage should correspond to the provided COSDictionary.");
    }

    @Test
    void testNext_ThrowsNoSuchElementException_WhenNoMorePages() {
        // Arrange
        // No pages added to the queue

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            pageIterator.next();
        }, "Expected NoSuchElementException when no pages are available.");
    }
}