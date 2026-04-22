package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

class PDPage_getContentStreams_Test {

    private PDPage testPage;

    @BeforeEach
    void setUp() {
        // Create a new PDPage instance for testing
        testPage = new PDPage();
    }

    @Test
    void testGetContentStreamsWithSingleStream() {
        // Create a COSStream and add it to the page's contents
        COSStream singleStream = new COSStream();
        testPage.getCOSObject().setItem(COSName.CONTENTS, singleStream);

        // Call the method under test
        Iterator<PDStream> contentStreams = testPage.getContentStreams();

        // Verify that the iterator returns one PDStream
        assertTrue(contentStreams.hasNext(), "Expected at least one content stream.");
        PDStream pdStream = contentStreams.next();
        assertEquals(singleStream, pdStream.getCOSObject(), "The returned PDStream should match the single COSStream added.");
        assertTrue(!contentStreams.hasNext(), "Expected no more content streams.");
    }

    @Test
    void testGetContentStreamsWithMultipleStreams() {
        // Create a COSArray with multiple COSStreams
        COSArray streamArray = new COSArray();
        COSStream firstStream = new COSStream();
        COSStream secondStream = new COSStream();
        streamArray.add(firstStream);
        streamArray.add(secondStream);
        testPage.getCOSObject().setItem(COSName.CONTENTS, streamArray);

        // Call the method under test
        Iterator<PDStream> contentStreams = testPage.getContentStreams();

        // Verify that the iterator returns two PDStreams
        assertTrue(contentStreams.hasNext(), "Expected at least one content stream.");
        PDStream firstPDStream = contentStreams.next();
        assertEquals(firstStream, firstPDStream.getCOSObject(), "The first returned PDStream should match the first COSStream added.");

        assertTrue(contentStreams.hasNext(), "Expected a second content stream.");
        PDStream secondPDStream = contentStreams.next();
        assertEquals(secondStream, secondPDStream.getCOSObject(), "The second returned PDStream should match the second COSStream added.");

        assertTrue(!contentStreams.hasNext(), "Expected no more content streams.");
    }
}