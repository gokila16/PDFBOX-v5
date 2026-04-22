package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDSeedValueCertificate_addOID_Test {

    private COSDictionary dictionary = new COSDictionary();

    @Test
    public void addOID_happyPath() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        byte[] oid = new byte[]{1, 2, 3, 4};
        instance.addOID(oid);
        Assertions.assertEquals(1, dictionary.getCOSArray(COSName.OID).size());
        Assertions.assertArrayEquals(oid, ((COSString) dictionary.getCOSArray(COSName.OID).getObject(0)).getString().getBytes());
    }

    @Test
    public void addOID_emptyArray() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        byte[] oid = new byte[0];
        instance.addOID(oid);
        Assertions.assertEquals(1, dictionary.getCOSArray(COSName.OID).size());
        Assertions.assertArrayEquals(oid, ((COSString) dictionary.getCOSArray(COSName.OID).getObject(0)).getString().getBytes());
    }

    @Test
    public void addOID_nullInput() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        byte[] oid = null; 
        Assertions.assertThrows(NullPointerException.class, () -> instance.addOID(oid));
    }
}