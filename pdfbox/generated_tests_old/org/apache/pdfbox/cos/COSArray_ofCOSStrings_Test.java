package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.util.Arrays;
import java.util.List;

public class COSArray_ofCOSStrings_Test {

    @Test
    public void testOfCOSStrings_withValidStrings() {
        // Arrange
        List<String> inputStrings = Arrays.asList("Hello", "World", "PDFBox");
        
        // Act
        COSArray resultArray = COSArray.ofCOSStrings(inputStrings);
        
        // Assert
        assertNotNull(resultArray, "The COSArray should not be null");
        assertEquals(3, resultArray.size(), "The COSArray should contain 3 COSString objects");
        
        // Assuming that the elements are of type COSString and have a method to get the string value
        assertEquals("Hello", ((COSString) resultArray.get(0)).getString(), "The first COSString should be 'Hello'");
        assertEquals("World", ((COSString) resultArray.get(1)).getString(), "The second COSString should be 'World'");
        assertEquals("PDFBox", ((COSString) resultArray.get(2)).getString(), "The third COSString should be 'PDFBox'");
    }

    @Test
    public void testOfCOSStrings_withEmptyList() {
        // Arrange
        List<String> inputStrings = Arrays.asList();
        
        // Act
        COSArray resultArray = COSArray.ofCOSStrings(inputStrings);
        
        // Assert
        assertNotNull(resultArray, "The COSArray should not be null");
        assertEquals(0, resultArray.size(), "The COSArray should be empty for an empty input list");
    }
}