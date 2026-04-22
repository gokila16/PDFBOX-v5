package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Mocking COSObjectable for testing purposes
class MockCOSObjectable implements COSObjectable {
    private final COSBase cosObject;

    public MockCOSObjectable(COSBase cosObject) {
        this.cosObject = cosObject;
    }

    @Override
    public COSBase getCOSObject() {
        return cosObject;
    }
}

// Mocking COSBase for testing purposes
class COSBase {
    private final Object object;

    public COSBase(Object object) {
        this.object = object;
    }

    // Additional methods can be added as needed
}

public class COSDictionaryMap_put_Test {

    private COSDictionaryMap<String, MockCOSObjectable> dictionaryMap;

    @BeforeEach
    public void setUp() {
        dictionaryMap = new COSDictionaryMap<>();
    }

    @Test
    public void testPutMethodStoresValueCorrectly() {
        // Arrange
        String key = "exampleKey";
        MockCOSObjectable value = new MockCOSObjectable(new COSBase(new Object()));

        // Act
        MockCOSObjectable returnedValue = dictionaryMap.put(key, value);

        // Assert
        assertNotNull(returnedValue, "Returned value should not be null");
        assertEquals(value, returnedValue, "The returned value should match the input value");
        assertEquals(value.getCOSObject(), dictionaryMap.get(key).getCOSObject(), "The COSObject should be stored correctly in the map");
    }

    @Test
    public void testPutMethodReplacesExistingValue() {
        // Arrange
        String key = "duplicateKey";
        MockCOSObjectable initialValue = new MockCOSObjectable(new COSBase(new Object()));
        MockCOSObjectable newValue = new MockCOSObjectable(new COSBase(new Object()));

        // Act
        dictionaryMap.put(key, initialValue);
        MockCOSObjectable returnedValue = dictionaryMap.put(key, newValue);

        // Assert
        assertEquals(initialValue, returnedValue, "The returned value should be the initial value before replacement");
        assertEquals(newValue.getCOSObject(), dictionaryMap.get(key).getCOSObject(), "The new COSObject should replace the old one in the map");
    }
}