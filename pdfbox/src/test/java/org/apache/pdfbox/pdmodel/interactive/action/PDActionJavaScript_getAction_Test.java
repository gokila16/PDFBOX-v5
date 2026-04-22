package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

class PDActionJavaScript_getAction_Test
{
    @Test
    void getActionReturnsStringWhenJSIsCOSString() throws Exception
    {
        PDActionJavaScript instance = new PDActionJavaScript();
        String expectedJsCode = "console.log('Hello from JS!');";
        instance.setJS(expectedJsCode);
        String result = instance.getAction();
        Assertions.assertEquals(expectedJsCode, result);
    }

    @Test
    void getActionReturnsTextWhenJSIsCOSStream() throws IOException
    {
        PDActionJavaScript instance = new PDActionJavaScript();
        COSDictionary streamDict = new COSDictionary();
        COSStream cosStream = new COSStream(streamDict);
        String expectedStreamContent = "stream content here";
        OutputStream os = cosStream.createRawOutputStream();
        os.write(expectedStreamContent.getBytes(StandardCharsets.UTF_8));
        os.close();
        instance.setJS(cosStream);
        String result = instance.getAction();
        Assertions.assertEquals(expectedStreamContent, result);
    }

    @Test
    void getActionReturnsNullWhenJSIsNeitherStringNorStream() throws Exception
    {
        PDActionJavaScript instance = new PDActionJavaScript();
        String result = instance.getAction();
        Assertions.assertNull(result);
    }
}