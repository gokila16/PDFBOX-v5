package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;

public class PDSignature_getContents_0_Test {

    @Test
    public void getContentsReturnsSignatureWhenPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        byte[] expectedBytes = "testSignature".getBytes(StandardCharsets.UTF_8);
        COSString cosString = new COSString(expectedBytes);
        dictionary.setItem(COSName.CONTENTS, cosString);
        PDSignature signature = new PDSignature(dictionary);

        // Method calls:
        byte[] actualBytes = signature.getContents();

        // Assertions:
        assertArrayEquals(expectedBytes, actualBytes);
    }

    @Test
    public void getContentsReturnsEmptyArrayWhenNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDSignature signature = new PDSignature(dictionary);

        // Method calls:
        byte[] actualBytes = signature.getContents();

        // Assertions:
        assertArrayEquals(new byte[0], actualBytes);
    }

    @Test
    public void getContentsReturnsEmptyArrayWhenNotCOSString() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.CONTENTS, cosArray);
        PDSignature signature = new PDSignature(dictionary);

        // Method calls:
        byte[] actualBytes = signature.getContents();

        // Assertions:
        assertArrayEquals(new byte[0], actualBytes);
    }
}