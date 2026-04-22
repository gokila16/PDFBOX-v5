package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_addOID_Test
{
    @Test
    void addOidWhenOidArrayInitiallyNull() throws Exception
    {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] oid = new byte[] { 1, 2, 3 };
        instance.addOID(oid);
        COSDictionary dictionary = instance.getCOSObject();
        COSArray actualArray = dictionary.getCOSArray(COSName.OID);
        List<String> stringList = actualArray.toCOSStringStringList();

        Assertions.assertNotNull(actualArray);
        Assertions.assertNotNull(stringList);
        Assertions.assertEquals(1, stringList.size());
        Assertions.assertEquals(new COSString(oid).getString(), stringList.get(0));
    }

    @Test
    void addOidWhenOidArrayAlreadyExists() throws Exception
    {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] oid1 = new byte[] { 1, 2, 3 };
        instance.addOID(oid1);
        byte[] oid2 = new byte[] { 4, 5, 6 };
        instance.addOID(oid2);
        COSDictionary dictionary = instance.getCOSObject();
        COSArray actualArray = dictionary.getCOSArray(COSName.OID);
        List<String> stringList = actualArray.toCOSStringStringList();

        Assertions.assertNotNull(actualArray);
        Assertions.assertNotNull(stringList);
        Assertions.assertEquals(2, stringList.size());
        Assertions.assertEquals(new COSString(oid1).getString(), stringList.get(0));
        Assertions.assertEquals(new COSString(oid2).getString(), stringList.get(1));
    }

    @Test
    void addOidWithEmptyByteArray() throws Exception
    {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] emptyOid = new byte[0];
        instance.addOID(emptyOid);
        COSDictionary dictionary = instance.getCOSObject();
        COSArray actualArray = dictionary.getCOSArray(COSName.OID);
        List<String> stringList = actualArray.toCOSStringStringList();

        Assertions.assertNotNull(actualArray);
        Assertions.assertNotNull(stringList);
        Assertions.assertEquals(1, stringList.size());
        Assertions.assertEquals(new COSString(emptyOid).getString(), stringList.get(0));
    }

    @Test
    void addOidWithNullByteArrayThrowsNPE() throws Exception
    {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] nullOid = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.addOID(nullOid));
    }
}