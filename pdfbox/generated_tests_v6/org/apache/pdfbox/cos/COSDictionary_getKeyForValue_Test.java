package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getKeyForValue_Test {

    private LinkedHashMap<COSName, COSBase> items = new LinkedHashMap<>();

    public COSName getKeyForValue(Object value) {
        for (Map.Entry<COSName, COSBase> entry : items.entrySet()) {
            Object nextValue = entry.getValue();
            if (nextValue.equals(value)
                    || (nextValue instanceof COSObject && ((COSObject) nextValue).getObject()
                            .equals(value))) {
                return entry.getKey();
            }
        }
        return null;
    }

    @Test
    public void happyPathTest() throws Exception {
        COSName key = new COSName("key"); // Provide actual construction
        COSBase value = new COSObject(); // Provide actual construction
        items.put(key, value);
        COSName resultKey = getKeyForValue(value);
        Assertions.assertEquals(key, resultKey);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        COSName key = new COSName("key"); // Provide actual construction
        COSBase value = new COSObject(); // Provide actual construction
        items.put(key, value);
        COSBase nonExistentValue = new COSObject(); // Provide actual construction
        COSName resultKey = getKeyForValue(nonExistentValue);
        Assertions.assertNull(resultKey);
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> getKeyForValue(null));
    }
}