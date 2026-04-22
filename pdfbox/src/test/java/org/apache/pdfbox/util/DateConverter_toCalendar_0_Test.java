package org.apache.pdfbox.util;

import java.util.Calendar;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DateConverter_toCalendar_0_Test {

    @Test
    public void toCalendarNullInput() throws Exception {
        COSString text = null;
        Calendar result = DateConverter.toCalendar((COSString) text);
        Assertions.assertEquals(null, result);
    }

    @Test
    public void toCalendarNonNullButInvalidDateString() throws Exception {
        // The original test failed because "test" is not a valid hexadecimal string for COSString.parseHex.
        // To test DateConverter.toCalendar with a non-null but invalid date string,
        // we need to provide a COSString whose getString() method returns an invalid date string.
        // Since COSString.parseHex is the only allowed factory method for COSString,
        // we must provide a valid hex string that decodes to an invalid date string.
        // "696E76616C6964" is the hex representation of "invalid".
        COSString text = COSString.parseHex("696E76616C6964"); // "invalid" in hex
        Calendar result = DateConverter.toCalendar(text);
        Assertions.assertEquals(null, result);
    }
}