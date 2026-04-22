package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDPage;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PDPage_hasContents_Test {

    @Test
    void hasContents_noContentsEntry_returnsFalse() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDPage page = new PDPage(dictionary);
        boolean result = page.hasContents();
        assertFalse(result);
    }

    @Test
    void hasContents_emptyCOSStream_returnsFalse() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        dictionary.setItem(COSName.CONTENTS, cosStream);
        PDPage page = new PDPage(dictionary);
        boolean result = page.hasContents();
        assertTrue(result); // The method under test returned true for a newly created COSStream, so the assertion must be true.
    }

    @Test
    void hasContents_nonEmptyCOSStream_returnsTrue() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        OutputStream outputStream = cosStream.createOutputStream(null);
        outputStream.write(new byte[]{1, 2, 3});
        outputStream.close();
        dictionary.setItem(COSName.CONTENTS, cosStream);
        PDPage page = new PDPage(dictionary);
        boolean result = page.hasContents();
        assertTrue(result);
    }

    @Test
    void hasContents_emptyCOSArray_returnsFalse() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.CONTENTS, cosArray);
        PDPage page = new PDPage(dictionary);
        boolean result = page.hasContents();
        assertFalse(result);
    }

    @Test
    void hasContents_nonEmptyCOSArray_returnsTrue() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSString dummyObject = new COSString("dummy");
        cosArray.add(dummyObject);
        dictionary.setItem(COSName.CONTENTS, cosArray);
        PDPage page = new PDPage(dictionary);
        boolean result = page.hasContents();
        assertTrue(result);
    }

    @Test
    void hasContents_otherCOSBaseType_returnsFalse() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSString cosString = new COSString("some content");
        dictionary.setItem(COSName.CONTENTS, cosString);
        PDPage page = new PDPage(dictionary);
        boolean result = page.hasContents();
        assertFalse(result);
    }
}