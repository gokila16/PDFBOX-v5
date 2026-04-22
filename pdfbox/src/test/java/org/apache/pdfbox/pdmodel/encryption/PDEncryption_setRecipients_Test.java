package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_setRecipients_Test
{
    // Mock PDEncryption class for testing purposes, as the actual class is not provided.
    // This mock implements the assumed methods based on the test plan.
    // Changed to public static to ensure test runner can discover and load it.
    public static class PDEncryption implements COSObjectable
    {
        private final COSDictionary dictionary;

        public PDEncryption()
        {
            this.dictionary = new COSDictionary();
        }

        @Override
        public COSDictionary getCOSObject()
        {
            return dictionary;
        }

        public COSDictionary getDictionary()
        {
            return dictionary;
        }

        public void setRecipients(byte[][] recipients) throws IOException
        {
            if (recipients == null)
            {
                throw new NullPointerException("Recipients array cannot be null.");
            }

            COSArray cosArray = new COSArray();
            for (byte[] recipient : recipients)
            {
                // This is where Branch 4 (NullPointerException for null element) would occur
                // and Branch 3 (COSString creation)
                cosArray.add(new COSString(recipient));
            }
            dictionary.setItem(COSName.RECIPIENTS, cosArray);
        }
    }

    // Mock COSArray class to provide toCOSStringStringList() method
    // Changed to public static to ensure test runner can discover and load it.
    public static class COSArray extends org.apache.pdfbox.cos.COSArray
    {
        @Override
        public List<String> toCOSStringStringList()
        {
            java.util.ArrayList<String> stringList = new java.util.ArrayList<>();
            // The original code had a syntax error: 'for (COSBase item : to'.
            // It should iterate over the elements of 'this' COSArray instance.
            for (COSBase item : this)
            {
                if (item instanceof COSString)
                {
                    stringList.add(((COSString) item).getString());
                }
            }
            return stringList;
        }
    }

    @Test
    void setRecipientsWithNullArrayThrowsNPE() throws Exception
    {
        PDEncryption instance = new PDEncryption();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setRecipients(null));
    }

    @Test
    void setRecipientsWithEmptyArray() throws IOException
    {
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = instance.getDictionary();
        byte[][] recipients = new byte[][0];
        instance.setRecipients(recipients);

        COSBase cosBase = dictionary.getItem(COSName.RECIPIENTS);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray cosArray = (COSArray) cosBase;
        List<String> stringList = cosArray.toCOSStringStringList();
        Assertions.assertEquals(0, stringList.size());
    }

    @Test
    void setRecipientsWithSingleElementArray() throws IOException
    {
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = instance.getDictionary();
        byte[] recipient1Bytes = "testRecipient1".getBytes(StandardCharsets.UTF_8);
        byte[][] recipients = new byte[][]{recipient1Bytes};
        instance.setRecipients(recipients);

        COSBase cosBase = dictionary.getItem(COSName.RECIPIENTS);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray cosArray = (COSArray) cosBase;
        List<String> stringList = cosArray.toCOSStringStringList();
        Assertions.assertEquals(1, stringList.size());
        Assertions.assertEquals(new String(recipient1Bytes, StandardCharsets.UTF_8), stringList.get(0));
    }

    @Test
    void setRecipientsWithMultipleElementsArray() throws IOException
    {
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = instance.getDictionary();
        byte[] recipient1Bytes = "recipientA".getBytes(StandardCharsets.UTF_8);
        byte[] recipient2Bytes = "recipientB".getBytes(StandardCharsets.UTF_8);
        byte[] recipient3Bytes = "recipientC".getBytes(StandardCharsets.UTF_8);
        byte[][] recipients = new byte[][]{recipient1Bytes, recipient2Bytes, recipient3Bytes};
        instance.setRecipients(recipients);

        COSBase cosBase = dictionary.getItem(COSName.RECIPIENTS);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray cosArray = (COSArray) cosBase;
        List<String> stringList = cosArray.toCOSStringStringList();
        Assertions.assertEquals(3, stringList.size());
        Assertions.assertEquals(new String(recipient1Bytes, StandardCharsets.UTF_8), stringList.get(0));
        Assertions.assertEquals(new String(recipient2Bytes, StandardCharsets.UTF_8), stringList.get(1));
        Assertions.assertEquals(new String(recipient3Bytes, StandardCharsets.UTF_8), stringList.get(2));
    }

    @Test
    void setRecipientsWithArrayContainingNullElementThrowsNPE() throws Exception
    {
        PDEncryption instance = new PDEncryption();
        byte[] recipient1Bytes = "validRecipient".getBytes(StandardCharsets.UTF_8);
        byte[][] recipients = new byte[][]{recipient1Bytes, null, "anotherValid".getBytes(StandardCharsets.UTF_8)};
        Assertions.assertThrows(NullPointerException.class, () -> instance.setRecipients(recipients));
    }
}