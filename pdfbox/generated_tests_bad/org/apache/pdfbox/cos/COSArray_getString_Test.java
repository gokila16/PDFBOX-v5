package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Stub class for COSString to make the test compilable
class COSString {
    private final String value;

    private COSString(String value) {
        this.value = value;
    }

    public static COSString parseHex(String hexString) throws IOException {
        if (hexString == null || hexString.length() % 2 != 0) {
            throw new IOException("Invalid hex string");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < hexString.length(); i += 2) {
            String hexPair = hexString.substring(i, i + 2);
            try {
                int charCode = Integer.parseInt(hexPair, 16);
                sb.append((char) charCode);
            } catch (NumberFormatException e) {
                throw new IOException("Invalid hex character sequence: " + hexPair, e);
            }
        }
        return new COSString(sb.toString());
    }

    public String getString() {
        return value;
    }
}

// Stub class for COSArray to make the test compilable
class COSArray {
    private final List<Object> objects = new ArrayList<>();

    public void add(Object obj) {
        objects.add(obj);
    }

    public int size() {
        return objects.size();
    }

    public String getString(int index, String defaultValue) {
        String retval = defaultValue;
        if (index < size()) {
            Object obj = objects.get(index);
            if (obj instanceof COSString) {
                retval = ((COSString) obj).getString();
            }
        }
        return retval;
    }
}

class COSArray_getString_Test {

    @Test
    @DisplayName("Test getString with valid index and COSString object")
    void testGetString_ValidIndex_COSString() throws Exception {
        COSArray cosArray = new COSArray();
        COSString expectedString = new COSString("Hello");
        cosArray.add(expectedString);
        cosArray.add(new COSString("World"));

        String result = cosArray.getString(0, "default");
        Assertions.assertEquals("Hello", result);
    }

    @Test
    @DisplayName("Test getString with valid index but non-COSString object")
    void testGetString_ValidIndex_NonCOSString() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(Integer.valueOf(123)); // Add a non-COSString object
        cosArray.add(new COSString("World"));

        String result = cosArray.getString(0, "default");
        Assertions.assertEquals("default", result);
    }

    @Test
    @DisplayName("Test getString with out-of-bounds index")
    void testGetString_OutOfBoundsIndex() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("Hello"));

        String result = cosArray.getString(1, "default");
        Assertions.assertEquals("default", result);
    }

    @Test
    @DisplayName("Test getString with empty array")
    void testGetString_EmptyArray() throws Exception {
        COSArray cosArray = new COSArray();

        String result = cosArray.getString(0, "default");
        Assertions.assertEquals("default", result);
    }

    @Test
    @DisplayName("Test getString with null defaultValue")
    void testGetString_NullDefaultValue() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(Integer.valueOf(123));

        String result = cosArray.getString(0, (String) null);
        Assertions.assertNull(result);
    }

    @Test
    @DisplayName("Test getString with valid index and COSString object, expecting null default")
    void testGetString_ValidIndex_COSString_NullDefault() throws Exception {
        COSArray cosArray = new COSArray();
        COSString expectedString = new COSString("Test");
        cosArray.add(expectedString);

        String result = cosArray.getString(0, (String) null);
        Assertions.assertEquals("Test", result);
    }
}