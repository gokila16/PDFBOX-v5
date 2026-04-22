package org.apache.pdfbox.util;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DateConverter_toISO8601_Test
{
    @Test
    public void testNullCalendarThrowsNPE() throws Exception
    {
        Assertions.assertThrows(NullPointerException.class, () -> DateConverter.toISO8601((Calendar) null));
    }

    @Test
    public void testStandardTimePositiveOffset() throws Exception
    {
        Calendar cal = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getTimeZone("Europe/Berlin");
        cal.setTimeZone(timeZone);
        cal.set(2023, Calendar.JANUARY, 15, 10, 30, 45);
        cal.set(Calendar.MILLISECOND, 0);
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-01-15T10:30:45+01:00", result);
    }

    @Test
    public void testStandardTimeNegativeOffset() throws Exception
    {
        Calendar cal = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getTimeZone("America/New_York");
        cal.setTimeZone(timeZone);
        cal.set(2023, Calendar.JANUARY, 15, 10, 30, 45);
        cal.set(Calendar.MILLISECOND, 0);
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-01-15T10:30:45-05:00", result);
    }

    @Test
    public void testDaylightSavingTimePositiveOffset() throws Exception
    {
        Calendar cal = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getTimeZone("Europe/Berlin");
        cal.setTimeZone(timeZone);
        cal.set(2023, Calendar.JULY, 15, 10, 30, 45);
        cal.set(Calendar.MILLISECOND, 0);
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-07-15T10:30:45+02:00", result);
    }

    @Test
    public void testDaylightSavingTimeNegativeOffset() throws Exception
    {
        Calendar cal = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getTimeZone("America/New_York");
        cal.setTimeZone(timeZone);
        cal.set(2023, Calendar.JULY, 15, 10, 30, 45);
        cal.set(Calendar.MILLISECOND, 0);
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-07-15T10:30:45-04:00", result);
    }

    @Test
    public void testUtcZeroOffset() throws Exception
    {
        Calendar cal = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        cal.setTimeZone(timeZone);
        cal.set(2023, Calendar.FEBRUARY, 20, 12, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-02-20T12:00:00+00:00", result);
    }
}