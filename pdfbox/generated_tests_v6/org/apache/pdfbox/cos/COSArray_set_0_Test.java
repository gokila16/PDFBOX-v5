package org.apache.pdfbox.cos;

import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSArray;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class COSArray_set_0_Test {

    @Test
    void happyPathSetTest() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosArray.set(0, cosDictionary);
        assertEquals(cosDictionary, cosArray.get(0));
    }

    @Test
    void edgeCaseSetTest() throws Exception {
        COSArray cosArray = new COSArray();
        assertThrows(IndexOutOfBoundsException.class, () -> cosArray.set(10, new COSDictionary()));
    }

    @Test
    void nullObjectSetTest() throws Exception {
        COSArray cosArray = new COSArray();
        assertThrows(NullPointerException.class, () -> cosArray.set(0, null));
    }
}