package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSoftMask_create_Test {

    @Test
    public void createWithCOSNameNoneReturnsNull() throws Exception {
        Assertions.assertEquals(null, PDSoftMask.create(COSName.NONE));
    }

    @Test
    public void createWithInvalidCOSNameReturnsNull() throws Exception {
        COSName dictionary = new COSName("SomeOtherName");
        Assertions.assertEquals(null, PDSoftMask.create(dictionary));
    }

    @Test
    public void createWithCOSDictionaryReturnsNewInstance() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        Assertions.assertNotNull(PDSoftMask.create(dictionary));
        Assertions.assertTrue(PDSoftMask.create(dictionary) instanceof PDSoftMask);
    }

    @Test
    public void createWithOtherCOSBaseReturnsNull() throws Exception {
        COSBase dictionary = new COSArray();
        Assertions.assertEquals(null, PDSoftMask.create(dictionary));
    }
}