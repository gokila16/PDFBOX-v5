package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.LinkedList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_getKeyUsage_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSArray array = new COSArray();
        COSString string1 = new COSString("111111111");
        COSString string2 = new COSString("000000000");
        array.add(string1);
        array.add(string2);
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.KEY_USAGE, (COSBase) array); // Corrected line
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        List<String> result = instance.getKeyUsage();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("111111111", result.get(0));
        Assertions.assertEquals("000000000", result.get(1));
    }

    @Test
    public void emptyArrayTest() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.KEY_USAGE, (COSBase) array); // Corrected line
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        List<String> result = instance.getKeyUsage();
        Assertions.assertNull(result);
    }

    @Test
    public void nullArrayTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        List<String> result = instance.getKeyUsage();
        Assertions.assertNull(result);
    }
}