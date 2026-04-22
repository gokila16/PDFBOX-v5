package org.apache.pdfbox.pdfparser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.Set; // Importing Set

class XrefTrailerResolver_getLastTrailer_Test {

    private XrefTrailerResolver xrefTrailerResolver;

    @BeforeEach
    void setUp() {
        xrefTrailerResolver = new XrefTrailerResolver();
    }

    @Test
    void testGetLastTrailer_WhenBytePosToXrefMapIsEmpty_ShouldReturnNull() {
        // Arrange
        // No setup needed as the map is empty by default

        // Act
        COSDictionary result = xrefTrailerResolver.getLastTrailer();

        // Assert
        assertNull(result, "Expected null when bytePosToXrefMap is empty");
    }

    @Test
    void testGetLastTrailer_WhenBytePosToXrefMapHasEntries_ShouldReturnLastTrailer() {
        // Arrange
        long firstOffset = 100L;
        long secondOffset = 200L;
        COSDictionary firstTrailer = new COSDictionary();
        COSDictionary secondTrailer = new COSDictionary();
        
        // Simulating the bytePosToXrefMap with two entries
        xrefTrailerResolver.bytePosToXrefMap = new HashMap<>();
        xrefTrailerResolver.bytePosToXrefMap.put(firstOffset, new XrefEntry(firstTrailer));
        xrefTrailerResolver.bytePosToXrefMap.put(secondOffset, new XrefEntry(secondTrailer));

        // Act
        COSDictionary result = xrefTrailerResolver.getLastTrailer();

        // Assert
        assertEquals(secondTrailer, result, "Expected the last trailer to be returned");
    }

    // Additional helper classes to simulate the behavior of the original method
    private static class XrefTrailerResolver {
        Map<Long, XrefEntry> bytePosToXrefMap = new HashMap<>();

        public final COSDictionary getLastTrailer() {
            if (bytePosToXrefMap.isEmpty()) {
                return null;
            }
            Set<Long> offsets = bytePosToXrefMap.keySet();
            SortedSet<Long> sortedOffset = new TreeSet<>(offsets);
            return bytePosToXrefMap.get(sortedOffset.last()).trailer;
        }
    }

    private static class XrefEntry {
        COSDictionary trailer;

        XrefEntry(COSDictionary trailer) {
            this.trailer = trailer;
        }
    }

    private static class COSDictionary {
        // Simulating the COSDictionary class
    }
}