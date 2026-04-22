package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class COSDictionaryMap_convertBasicTypesToMap_Test
{
    // Assuming COSDictionaryMap class exists with the static method:
    // public static Map<String, Object> convertBasicTypesToMap( COSDictionary map ) throws IOException

    @Test
    void convertBasicTypesToMap_nullInput_returnsNull() throws IOException
    {
        // Setup: none
        // Method calls: COSDictionaryMap.convertBasicTypesToMap((COSDictionary) null)
        Map<String, Object> result = COSDictionaryMap.convertBasicTypesToMap((COSDictionary) null);
        // Assertions: assertNull(result)
        assertNull(result);
    }

    @Test
    void convertBasicTypesToMap_emptyDictionary_returnsEmptyMap() throws IOException
    {
        // Setup: COSDictionary map = new COSDictionary();
        COSDictionary map = new COSDictionary();
        // Method calls: COSDictionaryMap.convertBasicTypesToMap(map)
        Map<String, Object> result = COSDictionaryMap.convertBasicTypesToMap(map);
        // Assertions:
        // assertNotNull(result)
        // assertTrue(result.isEmpty())
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}