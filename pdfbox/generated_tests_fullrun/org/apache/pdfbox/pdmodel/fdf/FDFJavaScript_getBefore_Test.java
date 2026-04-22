package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.fdf.FDFJavaScript;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction; // Keep import as it was in original test

public class FDFJavaScript_getBefore_Test {

    @Test
    void getBeforeReturnsStringWhenCOSStringIsPresent() throws Exception {
        // Setup:
        FDFJavaScript instance = new FDFJavaScript();
        // FDFJavaScript has its own getCOSObject() method, no cast to PDAction is needed.
        COSDictionary dictionary = instance.getCOSObject();
        String expectedString = "console.log('Hello from COSString');";
        COSString cosString = new COSString(expectedString);
        dictionary.setItem(COSName.BEFORE, cosString);

        // Method calls:
        String result = instance.getBefore();

        // Assertions:
        Assertions.assertEquals(expectedString, result);
    }

    @Test
    void getBeforeReturnsStringWhenCOSStreamIsPresent() throws Exception {
        // Setup:
        FDFJavaScript instance = new FDFJavaScript();
        // FDFJavaScript has its own getCOSObject() method, no cast to PDAction is needed.
        COSDictionary dictionary = instance.getCOSObject();
        String expectedStreamContent = "alert('Stream JS content');";
        // COSStream itself extends COSDictionary, so it acts as its own dictionary.
        // The streamParentDictionary variable is not needed.
        COSStream cosStream = new COSStream();
        OutputStream outputStream = cosStream.createOutputStream(null);
        outputStream.write(expectedStreamContent.getBytes(StandardCharsets.UTF_8));
        outputStream.close();
        dictionary.setItem(COSName.BEFORE, cosStream);

        // Method calls:
        String result = instance.getBefore();

        // Assertions:
        Assertions.assertEquals(expectedStreamContent, result);
    }

    @Test
    void getBeforeReturnsNullWhenNoEntryIsPresent() throws Exception {
        // Setup:
        FDFJavaScript instance = new FDFJavaScript();
        // The dictionary is assumed to be empty or not contain COSName.BEFORE by default.

        // Method calls:
        String result = instance.getBefore();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getBeforeReturnsNullWhenOtherCOSBaseTypeIsPresent() throws Exception {
        // Setup:
        FDFJavaScript instance = new FDFJavaScript();
        // FDFJavaScript has its own getCOSObject() method, no cast to PDAction is needed.
        COSDictionary dictionary = instance.getCOSObject();
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.BEFORE, cosArray);

        // Method calls:
        String result = instance.getBefore();

        // Assertions:
        Assertions.assertNull(result);
    }
}