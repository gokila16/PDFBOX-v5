package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;

class COSArray_toCOSStringStringList_Test {

    @Test
    void testToCOSStringStringList_withValidCOSStrings() {
        // Arrange: Create a COSArray with COSString objects
        COSArray cosArray = new COSArray();
        COSString cosString1 = new COSString("FirstString");
        COSString cosString2 = new COSString("SecondString");
        COSString cosString3 = new COSString("ThirdString");
        
        cosArray.add(cosString1);
        cosArray.add(cosString2);
        cosArray.add(cosString3);
        
        // Act: Call the method to be tested
        List<String> result = cosArray.toCOSStringStringList();
        
        // Assert: Verify the result is as expected
        List<String> expected = Arrays.asList("FirstString", "SecondString", "ThirdString");
        assertEquals(expected, result, "The list of strings should match the expected values.");
    }

    @Test
    void testToCOSStringStringList_withEmptyCOSArray() {
        // Arrange: Create an empty COSArray
        COSArray cosArray = new COSArray();
        
        // Act: Call the method to be tested
        List<String> result = cosArray.toCOSStringStringList();
        
        // Assert: Verify the result is an empty list
        assertTrue(result.isEmpty(), "The result should be an empty list for an empty COSArray.");
    }

    @Test
    void testToCOSStringStringList_withNonCOSStringObjects() {
        // Arrange: Create a COSArray with mixed types
        COSArray cosArray = new COSArray();
        COSString cosString = new COSString("ValidString");
        
        // Create a mock or a simple instance of COSBase for COSObject
        COSBase mockCOSBase = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // Minimal implementation to satisfy the abstract method
            }
        };
        COSObject nonCOSStringObject = new COSObject(mockCOSBase); // Use a valid constructor
        
        cosArray.add(cosString);
        cosArray.add(nonCOSStringObject);
        
        // Act: Call the method to be tested
        // This should throw a ClassCastException or similar, depending on implementation
        Exception exception = assertThrows(ClassCastException.class, () -> {
            cosArray.toCOSStringStringList();
        });
        
        // Assert: Verify that the exception is thrown
        assertNotNull(exception, "A ClassCastException should be thrown when non-COSString objects are present.");
    }
}