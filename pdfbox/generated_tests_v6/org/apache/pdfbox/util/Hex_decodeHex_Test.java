package org.apache.pdfbox.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Hex_decodeHex_Test {

    private static final Log LOG = LogFactory.getLog(Hex_decodeHex_Test.class);

    @Test
    public void decodeHex_validHexString_returnsByteArray() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream((16 + 1) / 2); 
        byte[] result = Hex.decodeHex("48656c6c6f"); // "Hello" in hex
        Assertions.assertArrayEquals(new byte[]{72, 101, 108, 108, 111}, result);
    }

    @Test
    public void decodeHex_invalidHexString_throwsNumberFormatException() {
        String invalidHex = "GH"; 
        Assertions.assertThrows(NumberFormatException.class, () -> Hex.decodeHex(invalidHex));
    }

    @Test
    public void decodeHex_emptyString_returnsEmptyByteArray() throws Exception {
        byte[] result = Hex.decodeHex("");
        Assertions.assertArrayEquals(new byte[]{}, result);
    }
}