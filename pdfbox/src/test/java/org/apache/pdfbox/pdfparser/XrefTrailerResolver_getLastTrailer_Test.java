package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;

public class XrefTrailerResolver_getLastTrailer_Test {

    @Test
    public void getLastTrailer_emptyMap_returnsNull() throws Exception {
        // Setup: XrefTrailerResolver instance = new XrefTrailerResolver();
        XrefTrailerResolver instance = new XrefTrailerResolver();

        // Method calls: XrefTrailerResolver.getLastTrailer()
        COSDictionary actualTrailer = instance.getLastTrailer();

        // Assertions: Assertions.assertEquals(null, COSDictionary actualTrailer)
        Assertions.assertEquals(null, actualTrailer);
    }

    @Test
    public void getLastTrailer_singleEntry_returnsTrailer() throws Exception {
        // Setup:
        // XrefTrailerResolver instance = new XrefTrailerResolver();
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // COSDictionary expectedTrailer = new COSDictionary();
        COSDictionary expectedTrailer = new COSDictionary();
        // ASSUMPTION: For the purpose of testing the 'not empty' branch, it is assumed that
        // XrefTrailerResolver has a public method 'void addXrefEntry(long offset, COSDictionary trailer)'
        // which allows populating the internal bytePosToXrefMap. This method is not explicitly
        // listed in the provided signatures but is necessary to achieve full branch coverage as per the requirements.
        // instance.addXrefEntry(100L, expectedTrailer);
        instance.addXrefEntry(100L, expectedTrailer);

        // Method calls: XrefTrailerResolver.getLastTrailer()
        COSDictionary actualTrailer = instance.getLastTrailer();

        // Assertions: Assertions.assertSame(expectedTrailer, COSDictionary actualTrailer)
        Assertions.assertSame(expectedTrailer, actualTrailer);
    }

    @Test
    public void getLastTrailer_multipleEntries_returnsLastTrailer() throws Exception {
        // Setup:
        // XrefTrailerResolver instance = new XrefTrailerResolver();
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // COSDictionary firstTrailer = new COSDictionary();
        COSDictionary firstTrailer = new COSDictionary();
        // COSDictionary secondTrailer = new COSDictionary();
        COSDictionary secondTrailer = new COSDictionary();
        // COSDictionary lastTrailer = new COSDictionary();
        COSDictionary lastTrailer = new COSDictionary();
        // ASSUMPTION: As stated in the previous test, assuming 'addXrefEntry' method exists.
        // instance.addXrefEntry(100L, firstTrailer);
        instance.addXrefEntry(100L, firstTrailer);
        // instance.addXrefEntry(50L, secondTrailer); // Smaller offset, added out of order
        instance.addXrefEntry(50L, secondTrailer);
        // instance.addXrefEntry(200L, lastTrailer);  // Largest offset
        instance.addXrefEntry(200L, lastTrailer);

        // Method calls: XrefTrailerResolver.getLastTrailer()
        COSDictionary actualTrailer = instance.getLastTrailer();

        // Assertions: Assertions.assertSame(lastTrailer, COSDictionary actualTrailer)
        Assertions.assertSame(lastTrailer, actualTrailer);
    }
}