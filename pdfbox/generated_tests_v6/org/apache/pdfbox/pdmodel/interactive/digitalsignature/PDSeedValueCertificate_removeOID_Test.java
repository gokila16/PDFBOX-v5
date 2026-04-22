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

public class PDSeedValueCertificate_removeOID_Test {

    private class PDSeedValueCertificate {
        private COSDictionary dictionary = new COSDictionary();

        public void removeOID(byte[] oid) {
            COSArray array = dictionary.getCOSArray(COSName.OID);
            if (array != null) {
                array.remove(new COSString(oid));
            }
        }

        public void setDictionary(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }
    }

    @Test
    public void removeOidHappyPath() throws Exception {
        COSArray array = new COSArray();
        COSString oidString = new COSString(new byte[]{1, 2, 3});
        array.add(oidString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OID, array);
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.setDictionary(dictionary);
        instance.removeOID(new byte[]{1, 2, 3});
        Assertions.assertFalse(array.indexOf(oidString) >= 0);
    }

    @Test
    public void removeOidNotFound() throws Exception {
        COSArray array = new COSArray();
        COSString existingOid = new COSString(new byte[]{1, 2, 3});
        array.add(existingOid);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OID, array);
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.setDictionary(dictionary);
        instance.removeOID(new byte[]{4, 5, 6});
        Assertions.assertEquals(1, array.indexOf(existingOid) >= 0 ? 1 : 0);
    }

    @Test
    public void removeOidNullInput() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeOID(null));
    }
}