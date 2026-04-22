package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.fdf.FDFField;

public class FDFField_getWidgetFieldFlags_Test
{
    @Test
    public void getWidgetFieldFlagsReturnsValueWhenFEntryIsCOSNumber() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber cosNumber = COSNumber.get("123");
        dictionary.setItem(COSName.F, cosNumber);
        FDFField fdfField = new FDFField(dictionary);

        // Method calls:
        Integer actualFlags = fdfField.getWidgetFieldFlags();

        // Assertions:
        assertEquals(Integer.valueOf(123), actualFlags);
    }

    @Test
    public void getWidgetFieldFlagsReturnsNullWhenFEntryIsNotPresent() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary);

        // Method calls:
        Integer actualFlags = fdfField.getWidgetFieldFlags();

        // Assertions:
        assertNull(actualFlags);
    }

    @Test
    public void getWidgetFieldFlagsThrowsClassCastExceptionWhenFEntryIsNotCOSNumber() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString cosString = new COSString("not a number");
        dictionary.setItem(COSName.F, cosString);
        FDFField fdfField = new FDFField(dictionary);

        // Method calls & Assertions:
        assertThrows(ClassCastException.class, () -> fdfField.getWidgetFieldFlags());
    }
}