package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.form.PDPushButton; // Added import for concrete class

public class PDButton_getValue_Test
{
    @Test
    void getValueReturnsOffWhenValueIsNotCOSName() throws Exception
    {
        COSDictionary fieldDictionary = new COSDictionary();
        COSString nonCOSNameValue = new COSString("SomeString");
        fieldDictionary.setItem(COSName.V, nonCOSNameValue);
        PDPushButton button = new PDPushButton(fieldDictionary); // Changed PDButton to PDPushButton

        String result = button.getValue();

        Assertions.assertEquals("Off", result);
    }

    @Test
    void getValueReturnsOffWhenValueIsNull() throws Exception
    {
        COSDictionary fieldDictionary = new COSDictionary();
        // No COSName.V item, so getInheritableAttribute(COSName.V) will return null
        PDPushButton button = new PDPushButton(fieldDictionary); // Changed PDButton to PDPushButton

        String result = button.getValue();

        Assertions.assertEquals("Off", result);
    }
}