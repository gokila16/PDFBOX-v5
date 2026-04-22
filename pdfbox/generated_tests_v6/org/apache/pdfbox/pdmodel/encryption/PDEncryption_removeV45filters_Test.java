package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDEncryption_removeV45filters_Test {

    private PDEncryption instance;
    private COSDictionary dictionary;

    @BeforeEach
    void setUp() {
        instance = new PDEncryption();
        dictionary = new COSDictionary();
    }

    @Test
    void removeV45filters_happyPath() throws Exception {
        dictionary.setItem(COSName.CF, null);
        dictionary.setItem(COSName.STM_F, null);
        dictionary.setItem(COSName.STR_F, null);
        instance.removeV45filters();
        assertNull(dictionary.getItem(COSName.CF));
        assertNull(dictionary.getItem(COSName.STM_F));
        assertNull(dictionary.getItem(COSName.STR_F));
    }

    @Test
    void removeV45filters_edgeCase() throws Exception {
        dictionary.setItem(COSName.CF, new COSString("testCF"));
        dictionary.setItem(COSName.STM_F, new COSString("testStmF"));
        dictionary.setItem(COSName.STR_F, new COSString("testStrF"));
        instance.removeV45filters();
        assertEquals(new COSString("testCF"), dictionary.getItem(COSName.CF));
        assertEquals(new COSString("testStmF"), dictionary.getItem(COSName.STM_F));
        assertEquals(new COSString("testStrF"), dictionary.getItem(COSName.STR_F));
    }

    @Test
    void removeV45filters_nullDictionary() throws Exception {
        dictionary = null; // Set dictionary to null
        assertThrows(NullPointerException.class, () -> instance.removeV45filters());
    }
}