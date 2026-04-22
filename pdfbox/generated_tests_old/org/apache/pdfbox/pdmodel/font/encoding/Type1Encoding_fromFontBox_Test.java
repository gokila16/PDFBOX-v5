package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.fontbox.encoding.Encoding;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Type1Encoding_fromFontBox_Test {

    @Test
    void testFromFontBox_createsCorrectEncoding() {
        // Arrange: Create a mock Encoding object with a sample code-to-name mapping
        Map<Integer, String> sampleCodeToNameMap = new HashMap<>();
        sampleCodeToNameMap.put(65, "A"); // ASCII for 'A'
        sampleCodeToNameMap.put(66, "B"); // ASCII for 'B'
        sampleCodeToNameMap.put(67, "C"); // ASCII for 'C'

        Encoding mockEncoding = new Encoding() {
            @Override
            public Map<Integer, String> getCodeToNameMap() {
                return sampleCodeToNameMap;
            }
        };

        // Act: Call the method under test
        Type1Encoding resultEncoding = Type1Encoding.fromFontBox(mockEncoding);

        // Assert: Verify that the encoding contains the expected mappings
        assertEquals("A", resultEncoding.getName(65), "Encoding for code 65 should be 'A'");
        assertEquals("B", resultEncoding.getName(66), "Encoding for code 66 should be 'B'");
        assertEquals("C", resultEncoding.getName(67), "Encoding for code 67 should be 'C'");
    }
}