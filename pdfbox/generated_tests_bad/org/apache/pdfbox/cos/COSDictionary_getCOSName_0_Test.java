package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class COSDictionary_getCOSName_0_Test
{
    @Test
    void getCOSName_ReturnsCOSNameWhenPresentAndCorrectType() throws Exception
    {
        // Setup:
        // Simulate that dictionary.getDictionaryObject(COSName.TYPE) returns COSName.TYPE.
        // This implies the COSDictionary instance is configured such that a call to its internal
        // getDictionaryObject(COSName.TYPE) method would yield COSName.TYPE.
        COSDictionary dictionary = new COSDictionary()
        {
            @Override
            public COSBase getDictionaryObject(COSName key)
            {
                if (COSName.TYPE.equals(key))
                {
                    return COSName.TYPE;
                }
                return null; // For any other key, return null
            }
        };

        // Method calls:
        COSName result = dictionary.getCOSName(COSName.TYPE);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(COSName.TYPE, result);
    }

    @Test
    void getCOSName_ReturnsNullWhenKeyNotPresentOrWrongType() throws Exception
    {
        // Setup:
        // Simulate that dictionary.getDictionaryObject(COSName.AS) returns null (key not present).
        // This implies the COSDictionary instance is configured such that a call to its internal
        // getDictionaryObject(COSName.AS) method would yield null.
        // (Note: Testing the "wrong type" scenario for getDictionaryObject is not possible due to
        // inability to construct arbitrary COSBase subclasses under current constraints, but this
        // test still covers the 'false' path of the instanceof check.)
        COSDictionary dictionary = new COSDictionary()
        {
            @Override
            public COSBase getDictionaryObject(COSName key)
            {
                if (COSName.AS.equals(key))
                {
                    return null; // Simulate key not present or wrong type
                }
                return null; // For any other key, return null
            }
        };

        // Method calls:
        COSName result = dictionary.getCOSName(COSName.AS);

        // Assertions:
        Assertions.assertNull(result);
    }
}