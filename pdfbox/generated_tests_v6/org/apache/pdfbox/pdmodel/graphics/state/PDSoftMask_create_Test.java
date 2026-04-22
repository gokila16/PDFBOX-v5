package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSoftMask_create_Test {

    private static final Log LOG = LogFactory.getLog(PDSoftMask_create_Test.class);

    @Test
    public void testCreateWithCOSDictionary() throws Exception {
        COSBase dictionary = new COSDictionary();
        PDSoftMask result = new PDSoftMask((COSDictionary) dictionary);
        Assertions.assertNotNull(result);
    }

    @Test
    public void testCreateWithCOSNameNone() throws Exception {
        COSBase dictionary = COSName.NONE;
        PDSoftMask result = PDSoftMask.create(dictionary);
        Assertions.assertNull(result);
    }

    @Test
    public void testCreateWithInvalidCOSName() throws Exception {
        COSBase dictionary = (COSBase) new COSName("InvalidName");
        PDSoftMask result = PDSoftMask.create(dictionary);
        Assertions.assertNull(result);
    }
}