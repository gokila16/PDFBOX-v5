package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.util.Arrays;
import java.util.List;

public class COSArray_ofCOSNames_Test {

    @Test
    public void testOfCOSNames_withValidStrings() {
        // Arrange
        List<String> inputStrings = Arrays.asList("Name1", "Name2", "Name3");

        // Act
        COSArray resultArray = COSArray.ofCOSNames(inputStrings);

        // Assert
        assertNotNull(resultArray, "The COSArray should not be null");
        assertEquals(3, resultArray.size(), "The COSArray should contain 3 COSName objects");
        assertEquals(COSName.getPDFName("Name1"), resultArray.get(0), "The first COSName should match 'Name1'");
        assertEquals(COSName.getPDFName("Name2"), resultArray.get(1), "The second COSName should match 'Name2'");
        assertEquals(COSName.getPDFName("Name3"), resultArray.get(2), "The third COSName should match 'Name3'");
    }

    @Test
    public void testOfCOSNames_withEmptyList() {
        // Arrange
        List<String> inputStrings = Arrays.asList();

        // Act
        COSArray resultArray = COSArray.ofCOSNames(inputStrings);

        // Assert
        assertNotNull(resultArray, "The COSArray should not be null");
        assertEquals(0, resultArray.size(), "The COSArray should be empty for an empty input list");
    }
}