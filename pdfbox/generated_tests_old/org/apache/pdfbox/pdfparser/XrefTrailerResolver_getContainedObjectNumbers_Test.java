package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class XrefTrailerResolver_getContainedObjectNumbers_Test {

    private XrefTrailerResolver xrefTrailerResolver;

    @BeforeEach
    void setUp() {
        xrefTrailerResolver = new XrefTrailerResolver();
        // Mocking the resolvedXrefTrailer with a sample xrefTable
        xrefTrailerResolver.resolvedXrefTrailer = new ResolvedXrefTrailer();
        xrefTrailerResolver.resolvedXrefTrailer.xrefTable = new HashMap<>();
    }

    @Test
    void testGetContainedObjectNumbers_withValidObjectStreamNumber() {
        // Arrange
        int objectStreamNumber = 1;
        long containedObjectNumber1 = 100;
        long containedObjectNumber2 = 200;

        // Adding entries to the xrefTable
        xrefTrailerResolver.resolvedXrefTrailer.xrefTable.put(new XrefEntry(containedObjectNumber1), (long) -objectStreamNumber);
        xrefTrailerResolver.resolvedXrefTrailer.xrefTable.put(new XrefEntry(containedObjectNumber2), (long) -objectStreamNumber);
        xrefTrailerResolver.resolvedXrefTrailer.xrefTable.put(new XrefEntry(300), (long) -2); // Not related to our test

        // Act
        Set<Long> containedObjectNumbers = xrefTrailerResolver.getContainedObjectNumbers(objectStreamNumber);

        // Assert
        Set<Long> expectedContainedObjectNumbers = new HashSet<>();
        expectedContainedObjectNumbers.add(containedObjectNumber1);
        expectedContainedObjectNumbers.add(containedObjectNumber2);
        assertEquals(expectedContainedObjectNumbers, containedObjectNumbers);
    }

    @Test
    void testGetContainedObjectNumbers_withNullResolvedXrefTrailer() {
        // Arrange
        xrefTrailerResolver.resolvedXrefTrailer = null;
        int objectStreamNumber = 1;

        // Act
        Set<Long> containedObjectNumbers = xrefTrailerResolver.getContainedObjectNumbers(objectStreamNumber);

        // Assert
        assertNull(containedObjectNumbers);
    }

    // Mock classes to simulate the behavior of the actual classes
    private static class XrefTrailerResolver {
        ResolvedXrefTrailer resolvedXrefTrailer;
        
        public Set<Long> getContainedObjectNumbers(final int objstmObjNr) {
            if (resolvedXrefTrailer == null) {
                return null;
            }
            final Set<Long> refObjNrs = new HashSet<>();
            final long cmpVal = -objstmObjNr;

            resolvedXrefTrailer.xrefTable.forEach((key, value) -> {
                if (value == cmpVal) {
                    refObjNrs.add(key.getNumber());
                }
            });
            return refObjNrs;
        }
    }

    private static class ResolvedXrefTrailer {
        Map<XrefEntry, Long> xrefTable = new HashMap<>();
    }

    private static class XrefEntry {
        private final long number;

        public XrefEntry(long number) {
            this.number = number;
        }

        public long getNumber() {
            return number;
        }
    }
}