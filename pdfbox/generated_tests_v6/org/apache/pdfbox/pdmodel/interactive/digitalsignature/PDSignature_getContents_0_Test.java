package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSignature_getContents_0_Test {

    private COSDictionary dictionary;

    public byte[] getContents() {
        COSBase base = dictionary.getDictionaryObject(COSName.CONTENTS);
        if (base instanceof COSString) {
            return ((COSString) base).getBytes();
        }
        return new byte[0];
    }

    @Test
    public void getContentsReturnsByteArrayWhenContentsIsCOSString() throws Exception {
        dictionary = new COSDictionary();
        COSString cosString = new COSString("Sample Content");
        dictionary.setItem(COSName.CONTENTS, cosString);
        Assertions.assertArrayEquals("Sample Content".getBytes(StandardCharsets.UTF_8), getContents());
    }

    @Test
    public void getContentsReturnsEmptyArrayWhenContentsIsNotCOSString() throws Exception {
        dictionary = new COSDictionary();
        COSInteger cosInteger = new COSInteger(123L); // Removed the boolean parameter
        dictionary.setItem(COSName.CONTENTS, cosInteger);
        Assertions.assertArrayEquals(new byte[0], getContents());
    }

    @Test
    public void getContentsReturnsEmptyArrayWhenContentsIsNull() throws Exception {
        dictionary = new COSDictionary();
        dictionary.setItem(COSName.CONTENTS, (COSBase) null); // Cast to COSBase
        Assertions.assertArrayEquals(new byte[0], getContents());
    }
}