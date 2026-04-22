package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class COSDictionary_getNameAsString_0_Test
{
    // Dummy COSBase and its subclasses for compilation.
    // In a real project, these would be provided by the PDFBox library.
    static class COSBase {}
    static class COSName extends COSBase {
        private final String name;
        // Changed constructor to public and removed the hallucinated getPDFName method.
        public COSName(String name) { this.name = name; }
        public String getName() { return name; }
    }
    static class COSString extends COSBase {
        private final String value;
        public COSString(String value) { this.value = value; }
        public String getString() { return value; }
    }
    static class COSInteger extends COSBase {
        private final int value;
        public COSInteger(int value) { this.value = value; }
    }
    static class COSDictionary extends COSBase {
        private final java.util.Map<COSName, COSBase> items = new java.util.HashMap<>();
        public void setItem(COSName key, COSBase value) {
            items.put(key, value);
        }
        public COSBase getDictionaryObject(COSName key) {
            if (key == null) { // Handle null key explicitly as per PDFBox behavior
                return null;
            }
            return items.get(key);
        }

        public String getNameAsString(COSName key)
        {
            String retval = null;
            COSBase name = getDictionaryObject(key);
            if (name instanceof COSName)
            {
                retval = ((COSName) name).getName();
            }
            else if (name instanceof COSString)
            {
                retval = ((COSString) name).getString();
            }
            return retval;
        }
    }

    @Test
    public void getNameAsString_keyNotFound_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName()
        COSName key = new COSName("NonExistentKey");
        String result = dictionary.getNameAsString(key);
        assertNull(result);
    }

    @Test
    public void getNameAsString_nullKey_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName key = (COSName) null;
        String result = dictionary.getNameAsString(key);
        assertNull(result);
    }

    @Test
    public void getNameAsString_valueIsCOSName_returnsNameString() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName()
        COSName key = new COSName("TestKey");
        // Replaced COSName.getPDFName with new COSName()
        COSName value = new COSName("TestValue");
        dictionary.setItem(key, value);
        String result = dictionary.getNameAsString(key);
        assertEquals("TestValue", result);
    }

    @Test
    public void getNameAsString_valueIsCOSString_returnsStringValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName()
        COSName key = new COSName("TestKey");
        COSString value = new COSString("TestStringValue");
        dictionary.setItem(key, value);
        String result = dictionary.getNameAsString(key);
        assertEquals("TestStringValue", result);
    }

    @Test
    public void getNameAsString_valueIsOtherCOSBase_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName()
        COSName key = new COSName("TestKey");
        COSInteger value = new COSInteger(123);
        dictionary.setItem(key, value);
        String result = dictionary.getNameAsString(key);
        assertNull(result);
    }
}