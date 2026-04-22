package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDPage_setUserUnit_Test {

    @Test
    public void shouldThrowIllegalArgumentExceptionWhenUserUnitIsZero() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDPage pdPage = new PDPage(cosDictionary);
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdPage.setUserUnit(0.0f));
    }

    @Test
    public void shouldThrowIllegalArgumentExceptionWhenUserUnitIsNegative() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDPage pdPage = new PDPage(cosDictionary);
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdPage.setUserUnit(-1.0f));
    }

    @Test
    public void shouldSetUserUnitWhenUserUnitIsPositive() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDPage pdPage = new PDPage(cosDictionary);
        float expectedUserUnit = 1.5f;
        pdPage.setUserUnit(expectedUserUnit);
        Assertions.assertEquals(expectedUserUnit, cosDictionary.getFloat(COSName.USER_UNIT), 0.001f);
    }
}