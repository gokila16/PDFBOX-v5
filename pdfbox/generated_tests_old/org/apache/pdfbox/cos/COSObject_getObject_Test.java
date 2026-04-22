package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

class COSObject_getObject_Test {

    @Mock
    private COSParser mockParser; // Ensure this class is available in your project

    private COSObject cosObject;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Assuming COSObject has a constructor that takes a COSObjectKey and a COSParser
        COSObjectKey key = new COSObjectKey(1, 0); // Example key, adjust as necessary
        cosObject = new COSObject(key, mockParser);
    }

    @Test
    void testGetObject_WhenNotDereferenced_ShouldDereferenceAndReturnBaseObject() throws IOException {
        // Arrange
        COSBase expectedBaseObject = new COSDictionary(); // Use a concrete subclass of COSBase
        when(mockParser.dereferenceCOSObject(cosObject)).thenReturn(expectedBaseObject);

        // Act
        COSBase actualBaseObject = cosObject.getObject();

        // Assert
        assertEquals(expectedBaseObject, actualBaseObject, "The returned base object should match the expected base object.");
        // Verify that the parser's dereference method was called
        verify(mockParser).dereferenceCOSObject(cosObject);
    }

    @Test
    void testGetObject_WhenAlreadyDereferenced_ShouldReturnBaseObjectWithoutDereferencingAgain() throws IOException {
        // Arrange
        COSBase expectedBaseObject = new COSDictionary(); // Use a concrete subclass of COSBase
        cosObject = new COSObject(expectedBaseObject, new COSObjectKey(1, 0), mockParser); // Adjust constructor as necessary

        // Act
        COSBase actualBaseObject = cosObject.getObject();

        // Assert
        assertEquals(expectedBaseObject, actualBaseObject, "The returned base object should match the already set base object.");
        // Verify that the parser's dereference method was not called
        verify(mockParser, never()).dereferenceCOSObject(cosObject);
    }

    @Test
    void testGetObject_WhenIOExceptionOccurs_ShouldReturnNull() throws IOException {
        // Arrange
        when(mockParser.dereferenceCOSObject(cosObject)).thenThrow(new IOException("Test Exception"));

        // Act
        COSBase actualBaseObject = cosObject.getObject();

        // Assert
        assertEquals(null, actualBaseObject, "The returned base object should be null when an IOException occurs.");
        // Verify that the parser's dereference method was called
        verify(mockParser).dereferenceCOSObject(cosObject);
    }
}