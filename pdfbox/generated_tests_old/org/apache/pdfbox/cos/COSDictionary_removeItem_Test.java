package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class COSDictionary_removeItem_Test {

    private COSDictionary cosDictionary;
    private COSName existingKey;
    private COSName nonExistingKey;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
        existingKey = COSName.getPDFName("ExistingKey");
        nonExistingKey = COSName.getPDFName("NonExistingKey");

        // Add an item to the dictionary for testing
        // Create a dummy COSBase object to use with COSObject
        COSBase dummyBase = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No-op implementation for testing
            }
        };
        cosDictionary.setItem(existingKey, new COSObject(dummyBase));
    }

    @Test
    void testRemoveItem_existingKey_removesItem() {
        // Verify the item exists before removal
        assertTrue(cosDictionary.containsKey(existingKey), "The dictionary should contain the existing key before removal.");

        // Remove the item
        cosDictionary.removeItem(existingKey);

        // Verify the item has been removed
        assertFalse(cosDictionary.containsKey(existingKey), "The dictionary should not contain the existing key after removal.");
    }

    @Test
    void testRemoveItem_nonExistingKey_doesNothing() {
        // Verify the item does not exist before removal
        assertFalse(cosDictionary.containsKey(nonExistingKey), "The dictionary should not contain the non-existing key before removal.");

        // Attempt to remove the non-existing item
        cosDictionary.removeItem(nonExistingKey);

        // Verify that the state of the dictionary has not changed
        assertFalse(cosDictionary.containsKey(nonExistingKey), "The dictionary should still not contain the non-existing key after removal attempt.");
    }
}