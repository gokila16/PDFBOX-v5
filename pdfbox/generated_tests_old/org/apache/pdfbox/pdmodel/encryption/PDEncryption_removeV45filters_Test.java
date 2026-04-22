package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class PDEncryption_removeV45filters_Test {

    private COSDictionary dictionary;
    private PDEncryption pdEncryption;

    @BeforeEach
    void setUp() {
        // Initialize the COSDictionary and PDEncryption objects
        dictionary = new COSDictionary();
        pdEncryption = new PDEncryption(dictionary);
    }

    @Test
    void testRemoveV45filters() {
        // Set initial values for CF, STM_F, and STR_F
        dictionary.setItem(COSName.CF, new COSDictionary());
        dictionary.setItem(COSName.STM_F, COSName.STM_F); // Use predefined COSName constant
        dictionary.setItem(COSName.STR_F, COSName.STR_F); // Use predefined COSName constant

        // Call the method under test
        pdEncryption.removeV45filters();

        // Assert that the entries are removed (set to null)
        assertNull(dictionary.getItem(COSName.CF), "CF entry should be null after removal");
        assertNull(dictionary.getItem(COSName.STM_F), "STM_F entry should be null after removal");
        assertNull(dictionary.getItem(COSName.STR_F), "STR_F entry should be null after removal");
    }
}