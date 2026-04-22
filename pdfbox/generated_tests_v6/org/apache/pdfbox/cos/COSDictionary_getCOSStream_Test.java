package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

public class COSDictionary_getCOSStream_Test {

    private COSDictionary dictionary;

    @BeforeEach
    public void setUp() {
        dictionary = new COSDictionary();
    }

    @Test
    @DisplayName("getCOSStreamReturnsCOSStreamWhenKeyExists")
    public void getCOSStreamReturnsCOSStreamWhenKeyExists() throws Exception {
        COSName key = new COSName("validKey");
        COSStream stream = new COSStream();
        dictionary.setItem(key, stream);

        COSStream result = dictionary.getCOSStream(key);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(stream, result);
    }

    @Test
    @DisplayName("getCOSStreamReturnsNullWhenKeyDoesNotExist")
    public void getCOSStreamReturnsNullWhenKeyDoesNotExist() throws Exception {
        COSName key = new COSName("nonExistentKey");

        COSStream result = dictionary.getCOSStream(key);
        Assertions.assertNull(result);
    }

    @Test
    @DisplayName("getCOSStreamThrowsNullPointerExceptionWhenKeyIsNull")
    public void getCOSStreamThrowsNullPointerExceptionWhenKeyIsNull() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> dictionary.getCOSStream((COSName) null));
    }
}