package org.apache.pdfbox.util;

import java.text.ParsePosition;
import java.util.Calendar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DateConverter_toCalendar_1_Test {

    @Test
    public void testToCalendarValidDate() throws Exception {
        Calendar calendar = DateConverter.toCalendar("D:2023-10-01");
        Assertions.assertNotNull(calendar);
    }

    @Test
    public void testToCalendarInvalidDate() throws Exception {
        Calendar calendar = DateConverter.toCalendar("D:invalid-date");
        Assertions.assertNull(calendar);
    }

    @Test
    public void testToCalendarEmptyString() throws Exception {
        Calendar calendar = DateConverter.toCalendar("");
        Assertions.assertNull(calendar);
    }

    @Test
    public void testToCalendarNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> DateConverter.toCalendar((String) null));
    }
}