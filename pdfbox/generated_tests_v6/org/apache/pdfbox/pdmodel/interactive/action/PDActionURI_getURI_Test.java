package org.apache.pdfbox.pdmodel.interactive.action;

import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionURI_getURI_Test {

    @Test
    public void happyPathValidURI() throws Exception {
        COSString cosString = new COSString("http://example.com");
        COSBase base = cosString;
        COSDictionary action = new COSDictionary();
        action.setItem(COSName.URI, base);
        String result = action.getString(COSName.URI);
        Assertions.assertEquals("http://example.com", result);
    }

    @Test
    public void edgeCaseUTF16BE() throws Exception {
        COSString cosString = COSString.parseHex("FEFF687474703A2F2F6578616D706C652E636F6D");
        COSBase base = cosString;
        COSDictionary action = new COSDictionary();
        action.setItem(COSName.URI, base);
        String result = action.getString(COSName.URI);
        Assertions.assertEquals("http://example.com", result);
    }

    @Test
    public void noURIProvided() throws Exception {
        COSDictionary action = new COSDictionary();
        String result = action.getString(COSName.URI);
        Assertions.assertNull(result);
    }
}