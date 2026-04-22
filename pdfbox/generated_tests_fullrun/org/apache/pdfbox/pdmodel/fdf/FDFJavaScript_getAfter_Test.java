package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;

public class FDFJavaScript_getAfter_Test {

    @Test
    public void getAfterReturnsStringWhenCOSStringPresent() throws Exception {
        FDFJavaScript instance = new FDFJavaScript();
        COSDictionary cosDictionary = instance.getCOSObject();
        COSString cosString = new COSString("test javascript code");
        cosDictionary.setItem(COSName.AFTER, cosString);
        String result = instance.getAfter();
        Assertions.assertEquals("test javascript code", result);
    }

    @Test
    public void getAfterReturnsStreamTextWhenCOSStreamPresent() throws IOException {
        FDFJavaScript instance = new FDFJavaScript();
        COSDictionary cosDictionary = instance.getCOSObject();
        COSStream cosStream = new COSStream();
        OutputStream outputStream = cosStream.createOutputStream(null);
        outputStream.write("stream javascript code".getBytes(StandardCharsets.UTF_8));
        outputStream.close();
        cosDictionary.setItem(COSName.AFTER, cosStream);
        String result = instance.getAfter();
        Assertions.assertEquals("stream javascript code", result);
    }

    @Test
    public void getAfterReturnsNullWhenAfterEntryIsMissing() throws Exception {
        FDFJavaScript instance = new FDFJavaScript();
        // The dictionary is empty by default, so COSName.AFTER will not be found.
        String result = instance.getAfter();
        Assertions.assertNull(result);
    }

    @Test
    public void getAfterReturnsNullWhenAfterEntryIsOtherType() throws Exception {
        FDFJavaScript instance = new FDFJavaScript();
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray cosArray = new COSArray(); // Example of another COSBase type
        cosDictionary.setItem(COSName.AFTER, cosArray);
        String result = instance.getAfter();
        Assertions.assertNull(result);
    }
}