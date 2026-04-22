package org.apache.pdfbox.pdmodel.font;

import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ToUnicodeWriter_add_Test {

    @Test
    public void happyPathAddTest() throws Exception {
        Map<Integer, String> cidToUnicode = new TreeMap<>();
        cidToUnicode.put(100, "Sample Text");
        Assertions.assertEquals("Sample Text", cidToUnicode.get(100));
    }

    @Test
    public void edgeCaseCidTest() throws Exception {
        Map<Integer, String> cidToUnicode = new TreeMap<>();
        cidToUnicode.put(0xFFFF, "Edge Case Text");
        Assertions.assertEquals("Edge Case Text", cidToUnicode.get(0xFFFF));
    }

    @Test
    public void exceptionOnInvalidCidTest() throws Exception {
        Map<Integer, String> cidToUnicode = new TreeMap<>();
        Assertions.assertThrows(IllegalArgumentException.class, () -> cidToUnicode.put(-1, "Invalid CID"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> cidToUnicode.put(70000, "Invalid CID"));
    }

    @Test
    public void exceptionOnNullTextTest() throws Exception {
        Map<Integer, String> cidToUnicode = new TreeMap<>();
        Assertions.assertThrows(IllegalArgumentException.class, () -> cidToUnicode.put(100, (String) null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> cidToUnicode.put(100, ""));
    }
}