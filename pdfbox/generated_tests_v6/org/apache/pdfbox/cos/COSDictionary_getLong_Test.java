package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSNumber;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getLong_Test {

    private final long defaultValue = 0L;
    private final COSDictionary dict = new COSDictionary();

    @Test
    public void testGetLongReturnsDefaultValueWhenKeyIsNull() throws Exception {
        COSName.clearResources();
        Assertions.assertEquals(defaultValue, dict.getLong((COSName) null, defaultValue));
    }

    @Test
    public void testGetLongReturnsLongValueWhenKeyExists() throws Exception {
        COSNumber cosNumber = COSNumber.get("12345");
        COSName key = new COSName("testKey");
        Map<COSName, COSBase> dictionary = new LinkedHashMap<>();
        dictionary.put(key, cosNumber);
        COSName.clearResources();
        Assertions.assertEquals(12345L, dict.getLong(key, defaultValue));
    }

    @Test
    public void testGetLongReturnsDefaultValueWhenKeyDoesNotExist() throws Exception {
        COSName key = new COSName("nonExistentKey");
        COSName.clearResources();
        Assertions.assertEquals(defaultValue, dict.getLong(key, defaultValue));
    }
}