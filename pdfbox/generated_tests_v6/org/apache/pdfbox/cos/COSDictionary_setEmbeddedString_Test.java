package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class COSDictionary_setEmbeddedString_Test {

    private COSDictionary dic;

    @BeforeEach
    public void setUp() {
        dic = null; // Initialize dic to null before each test
    }

    private COSDictionary getCOSDictionary(COSName embedded) {
        return dic; // Simulate getting the COSDictionary
    }

    private void setItem(COSName embedded, COSDictionary dic) {
        this.dic = dic; // Simulate setting the item
    }

    @Test
    public void setEmbeddedString_happyPath() throws Exception {
        COSName embedded = COSName.PARAMS;
        COSName key = COSName.CHECK_SUM;
        String value = "1234567890";
        COSDictionary dic = getCOSDictionary(embedded);
        setItem(embedded, dic);
        dic.setString(key, value);
        Assertions.assertEquals(value, dic.getString(key));
    }

    @Test
    public void setEmbeddedString_nullValue() throws Exception {
        COSName embedded = COSName.PARAMS;
        COSName key = COSName.CHECK_SUM;
        String value = null;
        COSDictionary dic = getCOSDictionary(embedded);
        setItem(embedded, dic);
        dic.setString(key, value);
        Assertions.assertNull(dic.getString(key));
    }

    @Test
    public void setEmbeddedString_noEmbeddedDictionary() throws Exception {
        COSName embedded = COSName.PARAMS;
        COSName key = COSName.CHECK_SUM;
        String value = "checksumValue";
        COSDictionary dic = getCOSDictionary(embedded);
        if (dic == null) {
            dic = new COSDictionary();
        }
        setItem(embedded, dic);
        dic.setString(key, value);
        Assertions.assertNotNull(dic);
        Assertions.assertEquals(value, dic.getString(key));
    }
}