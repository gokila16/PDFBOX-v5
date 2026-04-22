package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

class COSDocument_getLinearizedDictionary_Test {

    private COSDocument cosDocument;
    private Map<COSObjectKey, Long> xrefTable;

    @BeforeEach
    void setUp() {
        // Initialize the COSDocument and the xrefTable
        cosDocument = mock(COSDocument.class);
        xrefTable = new HashMap<>();
        
        // Set up the xrefTable in the COSDocument
        when(cosDocument.getXrefTable()).thenReturn(xrefTable);
    }

    @Test
    void testGetLinearizedDictionaryReturnsNonNullWhenLinearized() {
        // Arrange
        COSObjectKey linearizedKey = new COSObjectKey(1, 0);
        COSDictionary linearizedDictionary = new COSDictionary();
        linearizedDictionary.setItem(COSName.LINEARIZED, COSBoolean.TRUE); // Use the constant for true
        
        // Simulate the object pool containing the linearized dictionary
        when(cosDocument.getObjectFromPool(linearizedKey)).thenReturn(new COSObject(linearizedDictionary));
        
        // Add the linearized key to the xrefTable with a positive offset
        xrefTable.put(linearizedKey, 100L);
        
        // Act
        COSDictionary result = cosDocument.getLinearizedDictionary();
        
        // Assert
        assertNotNull(result, "Expected a non-null linearized dictionary.");
    }

    @Test
    void testGetLinearizedDictionaryReturnsNullWhenNotLinearized() {
        // Arrange
        COSObjectKey nonLinearizedKey = new COSObjectKey(2, 0);
        COSDictionary nonLinearizedDictionary = new COSDictionary();
        nonLinearizedDictionary.setItem(COSName.LINEARIZED, COSBoolean.FALSE); // Use the constant for false
        
        // Simulate the object pool containing a non-linearized dictionary
        when(cosDocument.getObjectFromPool(nonLinearizedKey)).thenReturn(new COSObject(nonLinearizedDictionary));
        
        // Add the non-linearized key to the xrefTable with a positive offset
        xrefTable.put(nonLinearizedKey, 200L);
        
        // Act
        COSDictionary result = cosDocument.getLinearizedDictionary();
        
        // Assert
        assertNull(result, "Expected a null result when no linearized dictionary is present.");
    }
}