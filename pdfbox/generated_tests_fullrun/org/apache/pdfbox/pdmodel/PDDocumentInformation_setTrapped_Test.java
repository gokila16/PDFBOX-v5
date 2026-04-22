package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDDocumentInformation_setTrapped_Test
{
    @Test
    void setTrappedWithNullValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        documentInformation.setTrapped((String) null);
        Assertions.assertNull(dictionary.getNameAsString(COSName.TRAPPED));
    }

    @Test
    void setTrappedWithTrueValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        documentInformation.setTrapped("True");
        Assertions.assertEquals("True", dictionary.getNameAsString(COSName.TRAPPED));
    }

    @Test
    void setTrappedWithFalseValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        documentInformation.setTrapped("False");
        Assertions.assertEquals("False", dictionary.getNameAsString(COSName.TRAPPED));
    }

    @Test
    void setTrappedWithUnknownValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        documentInformation.setTrapped("Unknown");
        Assertions.assertEquals("Unknown", dictionary.getNameAsString(COSName.TRAPPED));
    }

    @Test
    void setTrappedWithInvalidValueThrowsException() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        Assertions.assertThrows(IllegalArgumentException.class, () -> documentInformation.setTrapped("Invalid"));
    }

    @Test
    void setTrappedWithEmptyStringThrowsException() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        Assertions.assertThrows(IllegalArgumentException.class, () -> documentInformation.setTrapped(""));
    }

    @Test
    void setTrappedWithCaseSensitiveValueThrowsException() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(dictionary);
        Assertions.assertThrows(IllegalArgumentException.class, () -> documentInformation.setTrapped("true"));
    }
}