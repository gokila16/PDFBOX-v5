package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSDictionary_setItem_1_Test {

    @Test
    public void setItemWithNonNullValue() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced the hallucinated COSName.getPDFName with a valid static COSName field.
        COSName key = COSName.A; 
        COSObjectable value = COSBoolean.getBoolean(true);
        
        // Method calls:
        dictionary.setItem(key, value);
        
        // Assertions:
        COSBase retrievedValue = dictionary.getItem(key);
        assertEquals(COSBoolean.TRUE, retrievedValue);
    }

    @Test
    public void setItemWithNullValueRemovesItem() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced the hallucinated COSName.getPDFName with a valid static COSName field.
        COSName key = COSName.A; 
        COSObjectable initialValue = COSBoolean.getBoolean(false);
        dictionary.setItem(key, initialValue); // Pre-populate the dictionary
        
        // Method calls:
        dictionary.setItem(key, (COSObjectable) null);
        
        // Assertions:
        COSBase retrievedValue = dictionary.getItem(key);
        assertNull(retrievedValue);
    }
}