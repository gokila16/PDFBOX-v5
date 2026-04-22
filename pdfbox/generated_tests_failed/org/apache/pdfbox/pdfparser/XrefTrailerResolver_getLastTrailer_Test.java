package org.apache.pdfbox.pdfparser;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class XrefTrailerResolver_getLastTrailer_Test {

    @Test
    void getLastTrailer_emptyMap_returnsNull() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // Method calls:
        COSDictionary result = instance.getLastTrailer();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getLastTrailer_singleEntry_returnsCorrectTrailer() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary expectedTrailer = new COSDictionary();
        // The original line 27: XrefTrailerResolver.XrefEntry entry = new XrefTrailerResolver.XrefEntry(0, 0, new COSObjectKey(0, 0), expectedTrailer);
        // This line caused a "cannot find symbol: class XrefEntry" error because XrefEntry is a private nested class.
        // Corrected: Use the public addEntry method of XrefTrailerResolver, which takes offset, COSObjectKey, and COSDictionary.
        instance.addEntry(100L, new COSObjectKey(0, 0), expectedTrailer);
        // Method calls:
        COSDictionary result = instance.getLastTrailer();
        // Assertions:
        Assertions.assertSame(expectedTrailer, result);
    }

    @Test
    void getLastTrailer_multipleEntries_returnsTrailerWithLargestOffset() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer1 = new COSDictionary();
        COSDictionary expectedTrailer = new COSDictionary(); // This will be associated with the largest offset
        COSDictionary trailer3 = new COSDictionary();

        // The original lines 45, 46, 47:
        // XrefTrailerResolver.XrefEntry entry1 = new XrefTrailerResolver.XrefEntry(0, 0, new COSObjectKey(0, 0), trailer1);
        // XrefTrailerResolver.XrefEntry entry2 = new XrefTrailerResolver.XrefEntry(0, 0, new COSObjectKey(0, 0), expectedTrailer);
        // XrefTrailerResolver.XrefEntry entry3 = new XrefTrailerResolver.XrefEntry(0, 0, new COSObjectKey(0, 0), trailer3);
        // These lines caused "cannot find symbol: class XrefEntry" errors because XrefEntry is a private nested class.
        // Corrected: Use the public addEntry method of XrefTrailerResolver for each entry.
        instance.addEntry(50L, new COSObjectKey(0, 0), trailer1); // Smallest offset
        instance.addEntry(200L, new COSObjectKey(0, 0), expectedTrailer); // Largest offset
        instance.addEntry(150L, new COSObjectKey(0, 0), trailer3); // Middle offset
        // Method calls:
        COSDictionary result = instance.getLastTrailer();
        // Assertions:
        Assertions.assertSame(expectedTrailer, result);
    }
}