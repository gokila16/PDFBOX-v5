package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class COSDictionary_setName_Test {

    @Test
    public void setNameWithValue() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName(String) as getPDFName is hallucinated
        COSName key = new COSName("TestKey");
        String value = "TestValue";

        // Method calls:
        dictionary.setName(key, value);

        // Assertions:
        COSBase retrieved = dictionary.getItem(key);
        Assertions.assertNotNull(retrieved);
        Assertions.assertTrue(retrieved instanceof COSName);
        ByteArrayOutputStream expectedStream = new ByteArrayOutputStream();
        // Replaced COSName.getPDFName with new COSName(String) as getPDFName is hallucinated
        COSName expectedName = new COSName(value);
        expectedName.writePDF(expectedStream);
        ByteArrayOutputStream actualStream = new ByteArrayOutputStream();
        ((COSName) retrieved).writePDF(actualStream);
        Assertions.assertArrayEquals(expectedStream.toByteArray(), actualStream.toByteArray());
    }

    @Test
    public void setNameWithNullValue() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName(String) as getPDFName is hallucinated
        COSName key = new COSName("TestKey");
        String initialValue = "InitialValue";
        dictionary.setName(key, initialValue); // Pre-populate to ensure removal
        String value = null;

        // Method calls:
        dictionary.setName(key, value);

        // Assertions:
        COSBase retrieved = dictionary.getItem(key);
        Assertions.assertNull(retrieved);
    }

    @Test
    public void setNameWithNullKey() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = null;
        String value = "TestValue";

        // Method calls:
        // No direct call, wrapped in assertThrows

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> dictionary.setName(key, value));
    }
}