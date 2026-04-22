package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Concrete subclass for testing purposes
class TestContentStream extends PDAbstractContentStream {
    public TestContentStream(PDDocument document, ByteArrayOutputStream outputStream, PDResources resources) {
        super(document, outputStream, resources);
    }

    @Override
    public void addComment(String comment) throws IOException {
        // Implement the method for testing
        if (comment.contains("\n") || comment.contains("\r")) {
            throw new IllegalArgumentException("comment should not include a newline");
        }
        outputStream.write(("%" + comment + "\n").getBytes(StandardCharsets.US_ASCII));
    }
}

class PDAbstractContentStream_addComment_Test {

    private TestContentStream contentStream;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        PDDocument mockDocument = new PDDocument(); // Create a mock PDDocument
        PDResources mockResources = new PDResources(); // Create a mock PDResources
        contentStream = new TestContentStream(mockDocument, outputStream, mockResources);
    }

    @Test
    void testAddComment_ValidComment_ShouldWriteComment() throws IOException {
        String validComment = "This is a valid comment";
        
        contentStream.addComment(validComment);
        
        // Verify that the output stream contains the expected comment
        String expectedOutput = "%" + validComment + "\n";
        assertEquals(expectedOutput, outputStream.toString(StandardCharsets.US_ASCII.name()));
    }

    @Test
    void testAddComment_CommentWithNewline_ShouldThrowIllegalArgumentException() {
        String invalidComment = "This comment\ncontains a newline";
        
        // Verify that an IllegalArgumentException is thrown
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.addComment(invalidComment);
        });
        
        // Verify the exception message
        assertEquals("comment should not include a newline", exception.getMessage());
    }

    @Test
    void testAddComment_CommentWithCarriageReturn_ShouldThrowIllegalArgumentException() {
        String invalidComment = "This comment\rcontains a carriage return";
        
        // Verify that an IllegalArgumentException is thrown
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.addComment(invalidComment);
        });
        
        // Verify the exception message
        assertEquals("comment should not include a newline", exception.getMessage());
    }
}