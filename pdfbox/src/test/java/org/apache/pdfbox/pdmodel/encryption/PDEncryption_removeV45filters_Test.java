package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSName;

public class PDEncryption_removeV45filters_Test {

    // Assuming PDEncryption is a class available in the classpath
    // and has the following methods:
    // public PDEncryption()
    // public void setFilter(COSName filter)
    // public void setStreamFilter(COSName streamFilter)
    // public void setStringFilter(COSName stringFilter)
    // public COSName getFilter()
    // public COSName getStreamFilter()
    // public COSName getStringFilter()
    // public void removeV45filters()

    @Test
    void removesAllV45FiltersWhenPresent() throws Exception {
        // Setup:
        PDEncryption instance = new PDEncryption();
        // Root cause: COSName.CF, COSName.STM_F, COSName.STR_F are likely not public static fields
        // or are not listed in ALLOWED DEPENDENCY SIGNATURES, leading to a compilation error
        // that Maven Surefire reports as "No tests matching pattern...".
        // Fix: Instantiate COSName objects using their string names.
        instance.setFilter(new COSName("CF"));
        instance.setStreamFilter(new COSName("STM_F"));
        instance.setStringFilter(new COSName("STR_F"));

        // Method calls:
        instance.removeV45filters();

        // Assertions:
        Assertions.assertNull(instance.getFilter());
        Assertions.assertNull(instance.getStreamFilter());
        Assertions.assertNull(instance.getStringFilter());
    }

    @Test
    void doesNothingWhenV45FiltersAreAlreadyNull() throws Exception {
        // Setup:
        PDEncryption instance = new PDEncryption();
        // Filters are typically null by default upon construction, so no explicit set calls are needed.

        // Method calls:
        instance.removeV45filters();

        // Assertions:
        Assertions.assertNull(instance.getFilter());
        Assertions.assertNull(instance.getStreamFilter());
        Assertions.assertNull(instance.getStringFilter());
    }
}