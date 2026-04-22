package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getObjectFromPath_Test {

    @Test
    void getObjectFromPath_emptyPathReturnsThis() throws Exception {
        // Scenario: Verifies that calling `getObjectFromPath` with an empty path string returns the `COSDictionary` instance itself.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("");
        // Assertions:
        Assertions.assertSame(dictionary, result);
    }

    @Test
    void getObjectFromPath_pathWithOnlySeparatorReturnsThis() throws Exception {
        // Scenario: Verifies that calling `getObjectFromPath` with a path string containing only the separator (assuming '/') returns the `COSDictionary` instance itself.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("/");
        // Assertions:
        Assertions.assertSame(dictionary, result);
    }

    @Test
    void getObjectFromPath_singleKeyReturnsDirectObject() throws Exception {
        // Scenario: Verifies that a single key path correctly retrieves a direct object from the dictionary.
        // Covers branches: Branch 2, Branch 4, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString expectedString = new COSString("value");
        COSName key = COSName.get("Key");
        dictionary.setItem(key, expectedString);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("Key");
        // Assertions:
        Assertions.assertSame(expectedString, result);
    }

    @Test
    void getObjectFromPath_nestedDictionaryReturnsCorrectObject() throws Exception {
        // Scenario: Verifies that a path navigating through nested dictionaries correctly retrieves the target object.
        // Covers branches: Branch 2, Branch 4, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSDictionary nestedDict = new COSDictionary();
        COSString expectedString = new COSString("nestedValue");
        COSName key1 = COSName.get("Key1");
        COSName key2 = COSName.get("Key2");
        nestedDict.setItem(key2, expectedString);
        dictionary.setItem(key1, nestedDict);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("Key1/Key2");
        // Assertions:
        Assertions.assertSame(expectedString, result);
    }

    @Test
    void getObjectFromPath_arrayByIndexReturnsCorrectObject() throws Exception {
        // Scenario: Verifies that a path navigating to an array and then by index correctly retrieves the target object.
        // Covers branches: Branch 2, Branch 3, Branch 4, Branch 5, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSString firstElement = new COSString("first");
        COSInteger secondElement = COSInteger.get(2);
        cosArray.add(firstElement);
        cosArray.add(secondElement);
        COSName arrayKey = COSName.get("ArrayKey");
        dictionary.setItem(arrayKey, cosArray);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("ArrayKey/[1]");
        // Assertions:
        Assertions.assertSame(secondElement, result);
    }

    @Test
    void getObjectFromPath_arrayByIndexWithBracketsReturnsCorrectObject() throws Exception {
        // Scenario: Verifies that a path navigating to an array and then by index with brackets correctly retrieves the target object.
        // Covers branches: Branch 2, Branch 3, Branch 4, Branch 5, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSString firstElement = new COSString("first");
        COSInteger secondElement = COSInteger.get(2);
        cosArray.add(firstElement);
        cosArray.add(secondElement);
        COSName arrayKey = COSName.get("ArrayKey");
        dictionary.setItem(arrayKey, cosArray);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("ArrayKey/[0]");
        // Assertions:
        Assertions.assertSame(firstElement, result);
    }

    @Test
    void getObjectFromPath_nestedArrayAndDictionaryReturnsCorrectObject() throws Exception {
        // Scenario: Verifies that a complex path involving dictionaries, arrays, and nested dictionaries correctly retrieves the target object.
        // Covers branches: Branch 2, Branch 3, Branch 4, Branch 5, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray annotsArray = new COSArray();
        COSDictionary annotDict = new COSDictionary();
        COSString rectValue = new COSString("rectValue");
        COSName rectKey = COSName.get("Rect");
        annotDict.setItem(rectKey, rectValue);
        annotsArray.add(annotDict);
        COSName annotsKey = COSName.get("Annots");
        dictionary.setItem(annotsKey, annotsArray);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("Annots/[0]/Rect");
        // Assertions:
        Assertions.assertSame(rectValue, result);
    }

    @Test
    void getObjectFromPath_invalidArrayIndexThrowsNumberFormatException() throws Exception {
        // Scenario: Verifies that an invalid array index string (non-numeric) throws a `NumberFormatException`.
        // Covers branches: Branch 2, Branch 3, Branch 4, Branch 6, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("element"));
        COSName arrayKey = COSName.get("ArrayKey");
        dictionary.setItem(arrayKey, cosArray);
        // Method calls:
        Assertions.assertThrows(NumberFormatException.class, () -> dictionary.getObjectFromPath("ArrayKey/[abc]"));
        // Assertions:
        // Assertions.assertThrows(NumberFormatException.class, () -> dictionary.getObjectFromPath("ArrayKey/[abc]")); // Already done above
    }

    @Test
    void getObjectFromPath_arrayIndexOutOfBoundsReturnsNull() throws Exception {
        // Scenario: Verifies that accessing an array with an out-of-bounds index returns `null` (assuming `COSArray.getObject` returns `null` for OOB).
        // Covers branches: Branch 2, Branch 3, Branch 4, Branch 5, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("element"));
        COSName arrayKey = COSName.get("ArrayKey");
        dictionary.setItem(arrayKey, cosArray);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("ArrayKey/[99]");
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getObjectFromPath_pathToNonContainerObjectReturnsObject() throws Exception {
        // Scenario: Verifies that a path ending in a non-container object (e.g., `COSString`) correctly returns that object.
        // Covers branches: Branch 2, Branch 4, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString expectedString = new COSString("leafValue");
        COSName key = COSName.get("LeafKey");
        dictionary.setItem(key, expectedString);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("LeafKey");
        // Assertions:
        Assertions.assertSame(expectedString, result);
    }

    @Test
    void getObjectFromPath_pathThroughNonContainerObjectReturnsNonContainerObject() throws Exception {
        // Scenario: Verifies that if a path segment points to a non-container object (like `COSString`), and the path continues, the non-container object is returned, as the loop continues without further navigation.
        // Covers branches: Branch 2, Branch 4, Branch 7, Branch 9
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString intermediateString = new COSString("intermediate");
        COSName key = COSName.get("IntermediateKey");
        dictionary.setItem(key, intermediateString);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("IntermediateKey/NextSegment");
        // Assertions:
        Assertions.assertSame(intermediateString, result);
    }

    @Test
    void getObjectFromPath_pathStartingWithSeparatorReturnsNull() throws Exception {
        // Scenario: Verifies that a path starting with a separator (e.g., `/Key`) results in `null` because the first empty segment lookup returns `null`.
        // Covers branches: Branch 2, Branch 4, Branch 7, Branch 9
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString expectedString = new COSString("value");
        COSName key = COSName.get("Key");
        dictionary.setItem(key, expectedString);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("/Key");
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getObjectFromPath_pathEndingWithSeparatorReturnsNull() throws Exception {
        // Scenario: Verifies that a path ending with a separator (e.g., `Key/`) returns `null` if the object at `Key` is a dictionary and `getDictionaryObject("")` returns `null`.
        // Covers branches: Branch 2, Branch 4, Branch 7, Branch 9
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSDictionary intermediateDict = new COSDictionary();
        COSString subValue = new COSString("subValue");
        intermediateDict.setItem(COSName.get("SubKey"), subValue); // Ensure intermediateDict is not empty
        COSName key = COSName.get("Key");
        dictionary.setItem(key, intermediateDict);
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("Key/");
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getObjectFromPath_nonExistentKeyReturnsNull() throws Exception {
        // Scenario: Verifies that a path with a non-existent key returns `null`.
        // Covers branches: Branch 2, Branch 4, Branch 7
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.get("ExistingKey"), new COSString("value"));
        // Method calls:
        COSBase result = dictionary.getObjectFromPath("NonExistentKey");
        // Assertions:
        Assertions.assertNull(result);
    }
}