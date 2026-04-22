package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Encoding_getInstance_Test {

    @Test
    public void testGetInstanceWithStandardEncoding() throws Exception {
        Encoding result = Encoding.getInstance(COSName.STANDARD_ENCODING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(StandardEncoding.INSTANCE, result);
    }

    @Test
    public void testGetInstanceWithWinAnsiEncoding() throws Exception {
        Encoding result = Encoding.getInstance(COSName.WIN_ANSI_ENCODING);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(WinAnsiEncoding.INSTANCE, result);
    }

    @Test
    public void testGetInstanceWithUnknownEncoding() throws Exception {
        Encoding result = Encoding.getInstance((COSName) null);
        Assertions.assertNull(result);
    }
}