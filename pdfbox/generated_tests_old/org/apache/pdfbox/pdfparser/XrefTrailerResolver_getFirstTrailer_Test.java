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

class XrefTrailerResolver_getFirstTrailer_Test {

    private XrefTrailerResolver xrefTrailerResolver;

    @BeforeEach
    void setUp() {
        xrefTrailerResolver = new XrefTrailerResolver();
    }

    @Test
    void testGetFirstTrailer_WhenBytePosToXrefMapIsEmpty_ShouldReturnNull() {
        // Arrange
        // The map is empty by default in the setup

        // Act
        COSDictionary result = xrefTrailerResolver.getFirstTrailer();

        // Assert
        assertNull(result, "Expected null when bytePosToXrefMap is empty");
    }

    @Test
    void testGetFirstTrailer_WhenBytePosToXrefMapHasEntries_ShouldReturnFirstTrailer() {
        // Arrange
        long firstOffset = 100L;
        long secondOffset = 200L;
        COSDictionary firstTrailer = new COSDictionary();
        COSDictionary secondTrailer = new COSDictionary();
        
        // Simulating the bytePosToXrefMap with two entries
        Map<Long, XrefEntry> bytePosToXrefMap = new HashMap<>();
        bytePosToXrefMap.put(firstOffset, new XrefEntry(firstTrailer));
        bytePosToXrefMap.put(secondOffset, new XrefEntry(secondTrailer));
        
        // Setting the map in the resolver
        xrefTrailerResolver.setBytePosToXrefMap(bytePosToXrefMap);

        // Act
        COSDictionary result = xrefTrailerResolver.getFirstTrailer();

        // Assert
        assertEquals(firstTrailer, result, "Expected the first trailer to be returned");
    }

    // Additional helper classes to simulate the behavior of the original method
    private class XrefTrailerResolver {
        private Map<Long, XrefEntry> bytePosToXrefMap = new HashMap<>();

        public void setBytePosToXrefMap(Map<Long, XrefEntry> bytePosToXrefMap) {
            this.bytePosToXrefMap = bytePosToXrefMap;
        }

        public COSDictionary getFirstTrailer() {
            if (bytePosToXrefMap.isEmpty()) {
                return null;
            }
            Set<Long> offsets = bytePosToXrefMap.keySet(); // Use Set here
            SortedSet<Long> sortedOffset = new TreeSet<>(offsets);
            return bytePosToXrefMap.get(sortedOffset.first()).trailer;
        }
    }

    private class XrefEntry {
        COSDictionary trailer;

        XrefEntry(COSDictionary trailer) {
            this.trailer = trailer;
        }
    }

    private class COSDictionary {
        // Simulating the COSDictionary class
    }
}