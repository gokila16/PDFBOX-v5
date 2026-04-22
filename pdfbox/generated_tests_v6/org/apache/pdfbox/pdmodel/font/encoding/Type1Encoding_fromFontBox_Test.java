package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.fontbox.encoding.Encoding;
import org.apache.pdfbox.cos.COSBase;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Type1Encoding_fromFontBox_Test {

    @Test
    public void happyPathTest() throws Exception {
        Encoding encoding = Encoding.getInstance((COSBase) null); // Using getInstance method with casted null
        Type1Encoding enc = Type1Encoding.fromFontBox(encoding);
        Assertions.assertNotNull(enc);
        Assertions.assertTrue(enc instanceof Type1Encoding);
    }

    @Test
    public void nullEncodingTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> Type1Encoding.fromFontBox(null));
    }

    @Test
    public void emptyEncodingTest() throws Exception {
        Encoding encoding = Encoding.getInstance((COSBase) null); // Using getInstance method with casted null
        Type1Encoding enc = Type1Encoding.fromFontBox(encoding);
        Assertions.assertNotNull(enc);
        Assertions.assertTrue(enc.getCodeToNameMap().isEmpty());  // Assuming getCodeToNameMap() checks for no entries in Type1Encoding.
    }
}