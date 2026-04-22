package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_addAll_2_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
        // Initialize the COSArray with some default values
        cosArray.add(new COSString("Initial1"));
        cosArray.add(new COSString("Initial2"));
    }

    @Test
    void testAddAllAtBeginning() {
        // Given
        Collection<COSBase> newObjects = Arrays.asList(new COSString("New1"), new COSString("New2"));
        
        // When
        cosArray.addAll(0, newObjects);
        
        // Then
        assertEquals(4, cosArray.size());
        assertEquals(new COSString("New1"), cosArray.get(0));
        assertEquals(new COSString("New2"), cosArray.get(1));
        assertEquals(new COSString("Initial1"), cosArray.get(2));
        assertEquals(new COSString("Initial2"), cosArray.get(3));
    }

    @Test
    void testAddAllAtEnd() {
        // Given
        Collection<COSBase> newObjects = Arrays.asList(new COSString("New3"), new COSString("New4"));
        
        // When
        cosArray.addAll(2, newObjects);
        
        // Then
        assertEquals(4, cosArray.size());
        assertEquals(new COSString("Initial1"), cosArray.get(0));
        assertEquals(new COSString("Initial2"), cosArray.get(1));
        assertEquals(new COSString("New3"), cosArray.get(2));
        assertEquals(new COSString("New4"), cosArray.get(3));
    }

    @Test
    void testAddAllInMiddle() {
        // Given
        Collection<COSBase> newObjects = Arrays.asList(new COSString("New5"), new COSString("New6"));
        
        // When
        cosArray.addAll(1, newObjects);
        
        // Then
        assertEquals(4, cosArray.size());
        assertEquals(new COSString("Initial1"), cosArray.get(0));
        assertEquals(new COSString("New5"), cosArray.get(1));
        assertEquals(new COSString("New6"), cosArray.get(2));
        assertEquals(new COSString("Initial2"), cosArray.get(3));
    }

    @Test
    void testAddAllEmptyCollection() {
        // Given
        Collection<COSBase> newObjects = new ArrayList<>();
        
        // When
        cosArray.addAll(1, newObjects);
        
        // Then
        assertEquals(2, cosArray.size());
        assertEquals(new COSString("Initial1"), cosArray.get(0));
        assertEquals(new COSString("Initial2"), cosArray.get(1));
    }
}