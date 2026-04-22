package org.apache.pdfbox.util;

import java.util.Calendar;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DateConverter_toCalendar_0_Test {

    @Test
    public void testToCalendarValidDate() throws Exception {
        COSString text = COSString.parseHex("20230315"); // Example hex for a valid date
        Calendar calendar = DateConverter.toCalendar(text);
        Assertions.assertNotNull(calendar);
        Assertions.assertEquals(2023, calendar.get(Calendar.YEAR));
        Assertions.assertEquals(2, calendar.get(Calendar.MONTH));
        Assertions.assertEquals(15, calendar.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void testToCalendarInvalidDate() throws Exception {
        COSString text = COSString.parseHex("invalidDateHex"); // Example hex for an invalid date
        Assertions.assertThrows(IOException.class, () -> DateConverter.toCalendar(text));
    }

    @Test
    public void testToCalendarNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> DateConverter.toCalendar((COSString) null));
    }
}