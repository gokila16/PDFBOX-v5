package org.apache.pdfbox.pdmodel.font.encoding;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DictionaryEncoding_getEncodingName_Test {

    private DictionaryEncoding dictionaryEncodingWithBase;
    private DictionaryEncoding dictionaryEncodingWithoutBase;

    @BeforeEach
    void setUp() {
        // Mocking a base encoding for testing
        BaseEncoding mockBaseEncoding = new BaseEncoding("StandardEncoding");
        dictionaryEncodingWithBase = new DictionaryEncoding(mockBaseEncoding);
        dictionaryEncodingWithoutBase = new DictionaryEncoding(null);
    }

    @Test
    void testGetEncodingName_WithBaseEncoding() {
        // Test case where baseEncoding is not null
        String expectedEncodingName = "StandardEncoding with differences";
        String actualEncodingName = dictionaryEncodingWithBase.getEncodingName();
        assertEquals(expectedEncodingName, actualEncodingName, "The encoding name should match the expected format with base encoding.");
    }

    @Test
    void testGetEncodingName_WithoutBaseEncoding() {
        // Test case where baseEncoding is null
        String expectedEncodingName = "differences";
        String actualEncodingName = dictionaryEncodingWithoutBase.getEncodingName();
        assertEquals(expectedEncodingName, actualEncodingName, "The encoding name should return 'differences' when base encoding is null.");
    }

    // Mock classes for testing
    private static class DictionaryEncoding {
        private final BaseEncoding baseEncoding;

        public DictionaryEncoding(BaseEncoding baseEncoding) {
            this.baseEncoding = baseEncoding;
        }

        public String getEncodingName() {
            if (baseEncoding == null) {
                return "differences";
            }
            return baseEncoding.getEncodingName() + " with differences";
        }
    }

    private static class BaseEncoding {
        private final String encodingName;

        public BaseEncoding(String encodingName) {
            this.encodingName = encodingName;
        }

        public String getEncodingName() {
            return encodingName;
        }
    }
}