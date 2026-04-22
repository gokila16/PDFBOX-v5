package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class FDFJavaScript_getBefore_Test {

    @Test
    void getBeforeReturnsStringWhenCOSStringIsPresent() throws Exception {
        FDFJavaScript instance = new FDFJavaScript();
        COSDictionary dictionary = (COSDictionary) ((PDActionJavaScript) instance).getCOSObject();
        COSString expectedString = new COSString("some javascript code");
        dictionary.setItem(COSName.BEFORE, expectedString);

        String actualString = instance.getBefore();

        Assertions.assertEquals("some javascript code", actualString);
    }

    @Test
    void getBeforeReturnsStreamTextWhenCOSStreamIsPresent() throws IOException {
        FDFJavaScript instance = new FDFJavaScript();
        COSDictionary dictionary = (COSDictionary) ((PDActionJavaScript) instance).getCOSObject();
        String streamContent = "console.log('stream content');";
        COSStream stream = new COSStream();
        OutputStream os = stream.createOutputStream(null);
        os.write(streamContent.getBytes(StandardCharsets.UTF_8));
        os.close();
        dictionary.setItem(COSName.BEFORE, stream);

        String actualString = instance.getBefore();

        Assertions.assertEquals("console.log('stream content');", actualString);
    }

    @Test
    void getBeforeReturnsNullWhenBeforeEntryIsMissing() throws Exception {
        FDFJavaScript instance = new FDFJavaScript();
        COSDictionary dictionary = (COSDictionary) ((PDActionJavaScript) instance).getCOSObject();
        // COSName.BEFORE is not set in the dictionary, or set to an unsupported type like COSArray
        // For this test, we leave it unset to simulate dictionary.getDictionaryObject returning null

        String actualString = instance.getBefore();

        Assertions.assertNull(actualString);
    }
}