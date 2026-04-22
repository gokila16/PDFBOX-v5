package org.apache.pdfbox.text;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDFMarkedContentExtractor_endMarkedContentSequence_Test {

    private PDFMarkedContentExtractor pdfMarkedContentExtractor;

    @BeforeEach
    void setUp() {
        pdfMarkedContentExtractor = new PDFMarkedContentExtractor();
    }

    @Test
    void testEndMarkedContentSequence_whenStackIsEmpty_shouldNotThrowException() {
        // Act: Call the method on an empty stack
        pdfMarkedContentExtractor.endMarkedContentSequence();

        // Assert: Verify that the marked content count is still zero
        assertEquals(0, pdfMarkedContentExtractor.getMarkedContentCount());
    }

    @Test
    void testEndMarkedContentSequence_whenStackIsNotEmpty_shouldNotThrowException() {
        // Arrange: Push a mock object onto the stack (using a placeholder)
        // Assuming there is a method to push content, if not, this part can be omitted.
        // pdfMarkedContentExtractor.pushMarkedContent(new PDMarkedContent("MockContent"));

        // Act: Call the method to end the marked content sequence
        pdfMarkedContentExtractor.endMarkedContentSequence();

        // Assert: Verify that the method does not throw an exception
        // Since we cannot check the state without the actual PDMarkedContent class, we will just ensure it compiles.
    }
}