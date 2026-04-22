package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.COSDictionary; // Importing COSDictionary

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class COSDictionaryMap_convert_Test {

    @Test
    void testConvert_WithEmptyMap_ShouldReturnNonNullCOSDictionary() {
        // Arrange
        Map<String, Object> inputMap = new HashMap<>();

        // Act
        COSDictionary resultDictionary = COSDictionaryMap.convert(inputMap);

        // Assert
        assertNotNull(resultDictionary);
    }
}