package org.apache.pdfbox.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Hex_getCharsUTF16BE_Test {

    @Test
    public void testGetCharsUTF16BE_HappyPath() throws Exception {
        char[] hexResult = Hex.getCharsUTF16BE("ab");
        Assertions.assertArrayEquals(new char[]{'0','0','6','1','0','0','6','2'}, hexResult);
    }

    @Test
    public void testGetCharsUTF16BE_EmptyString() throws Exception {
        char[] hexResult = Hex.getCharsUTF16BE("");
        Assertions.assertArrayEquals(new char[]{}, hexResult);
    }

    @Test
    public void testGetCharsUTF16BE_NullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> Hex.getCharsUTF16BE((String) null));
    }
}