package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_getKeyForValue_Test
{
    @Test
    void getKeyForValue_emptyDictionary_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        Object searchValue = COSName.A; 
        COSName result = dictionary.getKeyForValue(searchValue);
        assertNull(result);
    }

    @Test
    void getKeyForValue_valueNotFound_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.B, COSName.C);
        dictionary.setItem(COSName.D, COSName.E);
        Object searchValue = COSName.F;
        COSName result = dictionary.getKeyForValue(searchValue);
        assertNull(result);
    }

    @Test
    void getKeyForValue_directMatch_returnsCorrectKey() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName expectedKey = COSName.B;
        COSName matchingValue = COSName.C;
        dictionary.setItem(expectedKey, matchingValue);
        dictionary.setItem(COSName.D, COSName.E);
        Object searchValue = matchingValue;
        COSName result = dictionary.getKeyForValue(searchValue);
        assertEquals(expectedKey, result);
    }

    @Test
    void getKeyForValue_directMatch_multipleEntries_returnsFirstKey() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.B, COSName.G);
        COSName expectedKey = COSName.D;
        COSName matchingValue = COSName.H;
        dictionary.setItem(expectedKey, matchingValue);
        dictionary.setItem(COSName.I, COSName.J);
        Object searchValue = matchingValue;
        COSName result = dictionary.getKeyForValue(searchValue);
        assertEquals(expectedKey, result);
    }

    @Test
    void getKeyForValue_valueIsNull_directMatch_returnsCorrectKey() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName expectedKey = COSName.B;
        dictionary.setItem(expectedKey, (COSBase) null);
        dictionary.setItem(COSName.D, COSName.E);
        Object searchValue = null;
        COSName result = dictionary.getKeyForValue(searchValue);
        assertEquals(expectedKey, result);
    }
}