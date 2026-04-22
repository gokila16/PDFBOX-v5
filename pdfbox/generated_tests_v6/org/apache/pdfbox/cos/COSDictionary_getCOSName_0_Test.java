package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class COSDictionary_getCOSName_0_Test {

    @Test
    public void getCosNameReturnsCosNameWhenKeyExists() throws IOException, URISyntaxException {
        COSDictionary cosDictionary = new COSDictionary();
        COSName expectedCOSName = COSName.KEY;
        cosDictionary.setItem(COSName.KEY, expectedCOSName);
        
        COSName actualCOSName = cosDictionary.getCOSName(COSName.KEY);
        Assertions.assertEquals(expectedCOSName, actualCOSName);
    }

    @Test
    public void getCosNameReturnsNullWhenKeyDoesNotExist() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        
        COSName actualCOSName = cosDictionary.getCOSName(COSName.NON_EXISTENT_KEY);
        Assertions.assertNull(actualCOSName);
    }

    @Test
    public void getCosNameThrowsNullPointerExceptionWhenKeyIsNull() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        
        Assertions.assertThrows(NullPointerException.class, () -> cosDictionary.getCOSName((COSName) null));
    }
}