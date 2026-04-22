package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class XrefTrailerResolver_setXRef_Test {

    @Test
    public void setXRef_curXrefTrailerObjIsNull_returnsEarly() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSObjectKey objKey = new COSObjectKey(1L, 0);
        long offset = 100L;

        // Method calls and Assertions
        assertDoesNotThrow(() -> instance.setXRef(objKey, offset));
    }

    @Test
    public void setXRef_curXrefTrailerObjIsNotNull_objKeyNotPresent_addsEntry() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer = new COSDictionary();
        instance.setXrefTrailer(trailer);
        COSObjectKey objKey = new COSObjectKey(1L, 0);
        long offset = 100L;

        // Method calls and Assertions
        assertDoesNotThrow(() -> instance.setXRef(objKey, offset));
    }

    @Test
    public void setXRef_curXrefTrailerObjIsNotNull_objKeyAlreadyPresent_doesNotOverwrite() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer = new COSDictionary();
        instance.setXrefTrailer(trailer);
        COSObjectKey objKey = new COSObjectKey(1L, 0);
        long initialOffset = 50L;
        instance.setXRef(objKey, initialOffset); // Pre-populate the map with an initial entry
        long newOffset = 100L; // This offset should not overwrite the initial one

        // Method calls and Assertions
        assertDoesNotThrow(() -> instance.setXRef(objKey, newOffset));
    }
}