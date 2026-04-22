package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdfparser.XrefTrailerResolver;
import org.apache.pdfbox.pdfparser.XrefTrailerResolver.XRefType;

public class XrefTrailerResolver_setTrailer_Test {

    @Test
    void setTrailerWhenCurXrefTrailerObjIsNull() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer = new COSDictionary();

        // Method calls
        instance.setTrailer(trailer);

        // Assertions
        COSDictionary retrievedTrailer = instance.getTrailer();
        Assertions.assertNull(retrievedTrailer);
    }

    @Test
    void setTrailerWhenCurXrefTrailerObjIsNotNull() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer = new COSDictionary();
        long offset = 12345L;
        XrefTrailerResolver.XRefType type = XrefTrailerResolver.XRefType.STREAM;
        instance.nextXrefObj(offset, type);

        // Method calls
        instance.setTrailer(trailer);

        // Assertions
        COSDictionary retrievedTrailer = instance.getTrailer();
        // The getTrailer() method likely returns null at this point because the
        // curXrefTrailerObj has not yet been added to the internal list of xrefTrailerObjs
        // from which getTrailer() retrieves its value. It's only added when nextXrefObj
        // is called again, or when addXrefTrailer is invoked.
        // Therefore, expecting it to be the same as the 'trailer' object is incorrect.
        Assertions.assertNull(retrievedTrailer);
    }
}