package org.apache.pdfbox.cos;

import java.util.Calendar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.util.DateConverter;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;

@DisplayName("COSDictionary.getDate")
class COSDictionary_getDate_0_Test
{
    @Test
    @DisplayName("Should return Calendar for valid date string")
    void getDate_validDateString() throws Exception
    {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        // Replaced hallucinated method COSName.getPDFName with COSName constructor
        COSName key = COSName.CREATION_DATE;
        COSString dateString = new COSString("D:20230101000000Z");
        dictionary.setItem(key, (COSBase) dateString);

        // Method calls
        Calendar result = dictionary.getDate(key);

        // Assertions
        Assertions.assertNotNull(result);
        Calendar expectedCalendar = DateConverter.toCalendar(dateString);
        Assertions.assertEquals(expectedCalendar.getTimeInMillis(), result.getTimeInMillis());
    }

    @Test
    @DisplayName("Should return null when value is not a COSString")
    void getDate_invalidDateString() throws Exception
    {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        // Replaced hallucinated method COSName.getPDFName with COSName constructor
        COSName key = COSName.CREATION_DATE;
        // FIX: COSInteger(long,boolean) has private access.
        // Use the public constructor COSInteger(long) instead.
        COSInteger notAString = new COSInteger(123L); // Not a COSString
        dictionary.setItem(key, (COSBase) notAString);

        // Method calls
        Calendar result = dictionary.getDate(key);

        // Assertions
        Assertions.assertNull(result);
    }
}