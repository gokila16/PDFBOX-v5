package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDDictionaryWrapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTransition_getDirection_Test {

    @Test
    public void getDirectionReturnsZeroWhenItemIsNull() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDDictionaryWrapper pdDictionaryWrapper = new PDDictionaryWrapper(cosDictionary);
        Assertions.assertEquals(COSInteger.ZERO, pdDictionaryWrapper.getDirection());
    }

    @Test
    public void getDirectionReturnsItemWhenItemIsPresent() throws Exception {
        COSInteger expectedItem = new COSInteger(1L); // Changed to long
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.DI, expectedItem);
        PDDictionaryWrapper pdDictionaryWrapper = new PDDictionaryWrapper(cosDictionary);
        Assertions.assertEquals(expectedItem, pdDictionaryWrapper.getDirection());
    }

    @Test
    public void getDirectionThrowsNullPointerExceptionWhenCOSObjectIsNull() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            PDDictionaryWrapper pdDictionaryWrapper = new PDDictionaryWrapper((COSDictionary) null);
            pdDictionaryWrapper.getDirection();
        });
    }
}