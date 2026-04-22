package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_retainAll_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray with some sample COSBase objects
        cosArray = new COSArray();
        cosArray.add(new COSString("Object1"));
        cosArray.add(new COSString("Object2"));
        cosArray.add(new COSString("Object3"));
    }

    @Test
    void testRetainAll_WithMatchingObjects_ShouldRetainOnlySpecifiedObjects() {
        // Given a collection of objects to retain
        List<COSBase> objectsToRetain = new ArrayList<>();
        objectsToRetain.add(new COSString("Object1"));
        objectsToRetain.add(new COSString("Object2"));

        // When retainAll is called
        cosArray.retainAll(objectsToRetain);

        // Then the COSArray should only contain the retained objects
        assertEquals(2, cosArray.size(), "COSArray should retain only 2 objects.");
        assertTrue(cosArray.contains(new COSString("Object1")), "COSArray should contain Object1.");
        assertTrue(cosArray.contains(new COSString("Object2")), "COSArray should contain Object2.");
        assertTrue(!cosArray.contains(new COSString("Object3")), "COSArray should not contain Object3.");
    }

    @Test
    void testRetainAll_WithNoMatchingObjects_ShouldClearTheArray() {
        // Given a collection of objects that do not match
        List<COSBase> objectsToRetain = new ArrayList<>();
        objectsToRetain.add(new COSString("Object4"));
        objectsToRetain.add(new COSString("Object5"));

        // When retainAll is called
        cosArray.retainAll(objectsToRetain);

        // Then the COSArray should be empty
        assertEquals(0, cosArray.size(), "COSArray should be empty after retaining non-matching objects.");
    }

    // Additional test cases can be added here for more scenarios
}