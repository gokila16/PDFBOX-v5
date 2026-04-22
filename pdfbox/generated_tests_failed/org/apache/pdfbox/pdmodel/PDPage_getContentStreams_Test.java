package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PDPage_getContentStreams_Test
{
    @Test
    @DisplayName("testNoContentStreams: Verifies that an empty iterator is returned when the page dictionary has no 'CONTENTS' entry.")
    void testNoContentStreams() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);

        Iterator<PDStream> contentStreams = page.getContentStreams();

        Assertions.assertNotNull(contentStreams);
        Assertions.assertFalse(contentStreams.hasNext());
    }

    @Test
    @DisplayName("testContentStreamIsSingleStream: Verifies that an iterator with one PDStream is returned when 'CONTENTS' is a single COSStream.")
    void testContentStreamIsSingleStream() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        pageDictionary.setItem(COSName.CONTENTS, cosStream);
        PDPage page = new PDPage(pageDictionary);

        Iterator<PDStream> contentStreams = page.getContentStreams();

        Assertions.assertNotNull(contentStreams);
        Assertions.assertTrue(contentStreams.hasNext());
        PDStream pdStream = contentStreams.next();
        Assertions.assertNotNull(pdStream);
        Assertions.assertFalse(contentStreams.hasNext());
    }

    @Test
    @DisplayName("testContentStreamIsEmptyArray: Verifies that an empty iterator is returned when 'CONTENTS' is an empty COSArray.")
    void testContentStreamIsEmptyArray() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        pageDictionary.setItem(COSName.CONTENTS, cosArray);
        PDPage page = new PDPage(pageDictionary);

        Iterator<PDStream> contentStreams = page.getContentStreams();

        Assertions.assertNotNull(contentStreams);
        Assertions.assertFalse(contentStreams.hasNext());
    }

    @Test
    @DisplayName("testContentStreamIsArrayWithOneStream: Verifies that an iterator with one PDStream is returned when 'CONTENTS' is a COSArray with one COSStream.")
    void testContentStreamIsArrayWithOneStream() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSStream cosStream1 = new COSStream();
        cosArray.add(cosStream1);
        pageDictionary.setItem(COSName.CONTENTS, cosArray);
        PDPage page = new PDPage(pageDictionary);

        Iterator<PDStream> contentStreams = page.getContentStreams();

        Assertions.assertNotNull(contentStreams);
        Assertions.assertTrue(contentStreams.hasNext());
        PDStream pdStream = contentStreams.next();
        Assertions.assertNotNull(pdStream);
        Assertions.assertFalse(contentStreams.hasNext());
    }

    @Test
    @DisplayName("testContentStreamIsArrayWithMultipleStreams: Verifies that an iterator with multiple PDStreams is returned when 'CONTENTS' is a COSArray with multiple COSStreams.")
    void testContentStreamIsArrayWithMultipleStreams() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSStream cosStream1 = new COSStream();
        COSStream cosStream2 = new COSStream();
        cosArray.add(cosStream1);
        cosArray.add(cosStream2);
        pageDictionary.setItem(COSName.CONTENTS, cosArray);
        PDPage page = new PDPage(pageDictionary);

        Iterator<PDStream> contentStreams = page.getContentStreams();

        Assertions.assertNotNull(contentStreams);
        Assertions.assertTrue(contentStreams.hasNext());
        PDStream pdStream1 = contentStreams.next();
        Assertions.assertNotNull(pdStream1);
        Assertions.assertTrue(contentStreams.hasNext());
        PDStream pdStream2 = contentStreams.next();
        Assertions.assertNotNull(pdStream2);
        Assertions.assertFalse(contentStreams.hasNext());
    }

    @Test
    @DisplayName("testContentStreamIsOtherCOSBaseType: Verifies that an empty iterator is returned when 'CONTENTS' is a COSBase type that is neither COSStream nor COSArray.")
    void testContentStreamIsOtherCOSBaseType() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        COSInteger cosInteger = new COSInteger(123L); // Corrected line
        pageDictionary.setItem(COSName.CONTENTS, cosInteger);
        PDPage page = new PDPage(pageDictionary);

        Iterator<PDStream> contentStreams = page.getContentStreams();

        Assertions.assertNotNull(contentStreams);
        Assertions.assertFalse(contentStreams.hasNext());
    }

    @Test
    @DisplayName("testContentStreamArrayContainsNonStreamObjectThrowsClassCastException: Verifies that a ClassCastException is thrown when a COSArray in 'CONTENTS' contains a non-COSStream object.")
    void testContentStreamArrayContainsNonStreamObjectThrowsClassCastException() throws Exception
    {
        COSDictionary pageDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSInteger cosInteger = new COSInteger(123L); // Corrected line
        cosArray.add(cosInteger);
        pageDictionary.setItem(COSName.CONTENTS, cosArray);
        PDPage page = new PDPage(pageDictionary);

        // The call to getContentStreams() will trigger the exception when next() is called
        Assertions.assertThrows(ClassCastException.class, () -> page.getContentStreams().next());
    }
}