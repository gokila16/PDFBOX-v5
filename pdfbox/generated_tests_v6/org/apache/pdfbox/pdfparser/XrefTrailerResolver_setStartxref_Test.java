package org.apache.pdfbox.pdfparser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class XrefTrailerResolver_setStartxref_Test {

    private static final Log LOG = LogFactory.getLog(XrefTrailerResolver_setStartxref_Test.class);
    private Map<Long, XrefTrailerObj> bytePosToXrefMap = new HashMap<>();

    @Test
    void testSetStartxrefWithValidPosition() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startxrefBytePosValue = 0L;
        instance.setStartxref(startxrefBytePosValue);
        Assertions.assertNotNull(instance.getTrailer());
    }

    @Test
    void testSetStartxrefWithInvalidPosition() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startxrefBytePosValue = -1L;
        instance.setStartxref(startxrefBytePosValue);
        Assertions.assertNotNull(instance.getTrailer());
    }

    @Test
    void testSetStartxrefCalledMultipleTimes() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startxrefBytePosValue1 = 0L;
        long startxrefBytePosValue2 = 100L;
        instance.setStartxref(startxrefBytePosValue1);
        instance.setStartxref(startxrefBytePosValue2);
        Assertions.assertEquals(startxrefBytePosValue1, instance.getTrailer().getLong(COSName.PREV, -1L));
    }
}