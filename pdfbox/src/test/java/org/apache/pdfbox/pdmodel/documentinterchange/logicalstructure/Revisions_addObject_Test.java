package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.*;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class Revisions_addObject_Test {

    @Test
    void addObjectSuccessfullyAddsElements() throws Exception {
        // Setup:
        Revisions<Object> instance = new Revisions<>(); // Fix: Explicitly specify generic type for Revisions
        Object object = new Object();
        int revisionNumber = 42;

        // Method calls:
        instance.addObject(object, revisionNumber);

        // Assertions:
        List objectsList = instance.getObjects();
        int objectsSize = objectsList.size();
        assertEquals(1, objectsSize);
        Object firstObject = objectsList.get(0);
        assertSame(object, firstObject);

        List revisionNumbersList = instance.getRevisionNumbers();
        int revisionNumbersSize = revisionNumbersList.size();
        assertEquals(1, revisionNumbersSize);
        Object firstRevisionNumberObject = revisionNumbersList.get(0);
        assertEquals(revisionNumber, firstRevisionNumberObject);
    }
}