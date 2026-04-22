package org.apache.pdfbox.cos;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class COSDictionary_getCOSName_1_Test {

    private COSDictionary dictionary;

    @BeforeEach
    public void setUp() {
        dictionary = new COSDictionary();
        COSName key = new COSName("KeyName");
        COSName expectedValue = new COSName("ExpectedValue");
        dictionary.setItem(key, expectedValue);
    }

    @Test
    public void getCosNameReturnsCorrectValueWhenKeyExists() throws Exception {
        COSName key = new COSName("KeyName");
        COSName expectedValue = new COSName("ExpectedValue");
        COSName actualValue = dictionary.getCOSName(key, new COSName("DefaultValue"));
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Test
    public void getCosNameReturnsDefaultValueWhenKeyDoesNotExist() throws Exception {
        COSName key = new COSName("NonExistentKey");
        COSName defaultValue = new COSName("DefaultValue");
        COSName actualValue = dictionary.getCOSName(key, defaultValue);
        Assertions.assertEquals(defaultValue, actualValue);
    }

    @Test
    public void getCosNameThrowsExceptionWhenKeyIsNull() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> dictionary.getCOSName((COSName) null, new COSName("DefaultValue")));
    }
}