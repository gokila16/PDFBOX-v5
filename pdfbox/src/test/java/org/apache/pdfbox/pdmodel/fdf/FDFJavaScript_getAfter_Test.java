package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.form.FDFJavaScript;
import java.io.IOException;
import java.io.OutputStream;

public class FDFJavaScript_getAfter_Test
{
    @Test
    public void getAfterReturnsStringWhenCOSStringPresent() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        String expected = "some javascript code";
        String hexString = "736F6D65206A61766173637269707420636F6465"; // ASCII "some javascript code" in hex
        COSString cosString = COSString.parseHex(hexString);
        dictionary.setItem(COSName.AFTER, cosString);
        FDFJavaScript instance = new FDFJavaScript(dictionary);

        String result = instance.getAfter();

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void getAfterReturnsStringWhenCOSStreamPresent() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        String expected = "stream javascript code";
        COSStream cosStream = new COSStream();
        OutputStream outputStream = cosStream.createOutputStream(null);
        outputStream.write(expected.getBytes());
        outputStream.close();
        dictionary.setItem(COSName.AFTER, cosStream);
        FDFJavaScript instance = new FDFJavaScript(dictionary);

        String result = instance.getAfter();

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void getAfterReturnsNullWhenEntryNotFound() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        FDFJavaScript instance = new FDFJavaScript(dictionary);

        String result = instance.getAfter();

        Assertions.assertNull(result);
    }

    @Test
    public void getAfterReturnsNullWhenOtherCOSBaseTypePresent() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.AFTER, cosArray);
        FDFJavaScript instance = new FDFJavaScript(dictionary);

        String result = instance.getAfter();

        Assertions.assertNull(result);
    }
}