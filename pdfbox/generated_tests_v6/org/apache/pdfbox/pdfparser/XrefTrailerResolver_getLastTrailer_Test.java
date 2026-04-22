package org.apache.pdfbox.pdfparser;

import java.util.HashMap;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class XrefTrailerResolver_getLastTrailer_Test {

    @Test
    public void getLastTrailerReturnsLastTrailerWhenExists() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // TODO: Add items to bytePosToXrefMap to ensure it is not empty.
        COSDictionary result = instance.getLastTrailer();
        Assertions.assertNotNull(result);
    }

    @Test
    public void getLastTrailerReturnsNullWhenNoTrailersExist() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary result = instance.getLastTrailer();
        Assertions.assertNull(result);
    }

    @Test
    public void getLastTrailerHandlesEmptyMap() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary result = instance.getLastTrailer();
        Assertions.assertNull(result);
    }
}