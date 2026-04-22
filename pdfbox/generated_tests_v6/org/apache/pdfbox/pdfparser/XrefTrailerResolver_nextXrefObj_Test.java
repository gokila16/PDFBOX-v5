package org.apache.pdfbox.pdfparser;

import java.util.HashMap;
import org.apache.pdfbox.pdfparser.XrefTrailerResolver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class XrefTrailerResolver_nextXrefObj_Test {

    @Test
    void happyPathTest() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startBytePos = 0L;
        org.apache.pdfbox.pdfparser.XRefType type = org.apache.pdfbox.pdfparser.XRefType.values()[0];
        instance.nextXrefObj(startBytePos, type);
        Assertions.assertNotNull(instance.bytePosToXrefMap.get(startBytePos));
        Assertions.assertEquals(type, instance.bytePosToXrefMap.get(startBytePos).xrefType);
    }

    @Test
    void edgeCaseTest() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startBytePos = -1L;
        org.apache.pdfbox.pdfparser.XRefType type = org.apache.pdfbox.pdfparser.XRefType.values()[0];
        instance.nextXrefObj(startBytePos, type);
        Assertions.assertNotNull(instance.bytePosToXrefMap.get(startBytePos));
        Assertions.assertEquals(type, instance.bytePosToXrefMap.get(startBytePos).xrefType);
    }

    @Test
    void nullTypeTest() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        long startBytePos = 0L;
        org.apache.pdfbox.pdfparser.XRefType type = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.nextXrefObj(startBytePos, type));
    }
}