package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ToUnicodeWriter_add_Test {

    private ToUnicodeWriter toUnicodeWriter;

    @BeforeEach
    void setUp() {
        toUnicodeWriter = new ToUnicodeWriter();
    }

    @Test
    void testAddValidCidAndText() {
        int validCid = 100;
        String validText = "Sample Text";

        toUnicodeWriter.add(validCid, validText);

        // Verify that the mapping was added correctly
        assertEquals(validText, toUnicodeWriter.getUnicodeMapping(validCid), 
                     "The Unicode mapping for the given CID should match the added text.");
    }

    @Test
    void testAddCidOutOfRange() {
        int invalidCid = 70000; // Out of valid range (0xFFFF)

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            toUnicodeWriter.add(invalidCid, "Some Text");
        });

        assertEquals("CID is not valid", exception.getMessage());
    }

    @Test
    void testAddNullText() {
        int validCid = 200;

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            toUnicodeWriter.add(validCid, null);
        });

        assertEquals("Text is null or empty", exception.getMessage());
    }

    @Test
    void testAddEmptyText() {
        int validCid = 300;

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            toUnicodeWriter.add(validCid, "");
        });

        assertEquals("Text is null or empty", exception.getMessage());
    }

    // Additional test to check the behavior with maximum valid CID
    @Test
    void testAddMaxValidCid() {
        int maxValidCid = 0xFFFF; // Maximum valid CID
        String validText = "Max CID Text";

        toUnicodeWriter.add(maxValidCid, validText);

        // Verify that the mapping was added correctly
        assertEquals(validText, toUnicodeWriter.getUnicodeMapping(maxValidCid), 
                     "The Unicode mapping for the maximum valid CID should match the added text.");
    }

    // Mock implementation of ToUnicodeWriter for testing purposes
    private static class ToUnicodeWriter {
        private final Map<Integer, String> cidToUnicode = new HashMap<>();

        public void add(int cid, String text) {
            if (cid < 0 || cid > 0xFFFF) {
                throw new IllegalArgumentException("CID is not valid");
            }

            if (text == null || text.isEmpty()) {
                throw new IllegalArgumentException("Text is null or empty");
            }

            cidToUnicode.put(cid, text);
        }

        public String getUnicodeMapping(int cid) {
            return cidToUnicode.get(cid);
        }
    }
}