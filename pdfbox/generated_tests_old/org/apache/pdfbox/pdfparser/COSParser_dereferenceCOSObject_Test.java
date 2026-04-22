package org.apache.pdfbox.pdfparser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

// Assuming COSObject, COSBase, and COSObjectKey are part of the org.apache.pdfbox.cos package
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.pdfparser.COSParser;

class COSParser_dereferenceCOSObject_Test {

    @Mock
    private COSObject mockCOSObject;

    @Mock
    private COSBase mockCOSBase;

    private COSParser cosParser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Assuming COSParser can be instantiated without a Source object
        cosParser = new COSParser(); // Adjust this line based on the actual constructor
    }

    @Test
    void testDereferenceCOSObject_ReturnsParsedObject() throws IOException {
        // Arrange
        COSObjectKey mockKey = new COSObjectKey(1, 0);
        when(mockCOSObject.getKey()).thenReturn(mockKey);
        when(cosParser.parseObjectDynamically(mockKey, false)).thenReturn(mockCOSBase);

        // Act
        COSBase result = cosParser.dereferenceCOSObject(mockCOSObject);

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(mockCOSBase, result, "The returned COSBase should match the parsed object");
        verify(mockCOSBase).setDirect(false);
        verify(mockCOSBase).setKey(mockKey);
    }

    @Test
    void testDereferenceCOSObject_NullParsedObject() throws IOException {
        // Arrange
        COSObjectKey mockKey = new COSObjectKey(2, 0);
        when(mockCOSObject.getKey()).thenReturn(mockKey);
        when(cosParser.parseObjectDynamically(mockKey, false)).thenReturn(null);

        // Act
        COSBase result = cosParser.dereferenceCOSObject(mockCOSObject);

        // Assert
        assertEquals(null, result, "The result should be null when the parsed object is null");
    }
}