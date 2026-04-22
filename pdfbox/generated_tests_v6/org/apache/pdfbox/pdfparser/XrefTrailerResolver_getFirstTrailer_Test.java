package org.apache.pdfbox.pdfparser;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class XrefTrailerResolver_getFirstTrailer_Test {

    @Test
    public void getFirstTrailerReturnsFirstTrailerWhenExists() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // TODO: Add a trailer to the instance's bytePosToXrefMap to ensure it is not empty.
        // Example: instance.bytePosToXrefMap.put(someLongValue, someXrefEntry);
        COSDictionary result = instance.getFirstTrailer();
        Assertions.assertNotNull(result);
    }

    @Test
    public void getFirstTrailerReturnsNullWhenNoTrailersExist() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary result = instance.getFirstTrailer();
        Assertions.assertNull(result);
    }

    @Test
    public void getFirstTrailerThrowsNullPointerExceptionWhenCalledOnEmptyInstance() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFirstTrailer());
    }
}