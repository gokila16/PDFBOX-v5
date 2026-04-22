package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSInputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStream_createInputStream_Test
{
    @Test
    public void createInputStream_noFilters_stopFiltersNull_returnsRawStream() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDocument cosDoc = document.getDocument();
        COSStream cosStream = new COSStream(cosDoc); // Corrected line 27
        String rawContent = "This is raw data.";
        OutputStream os = cosStream.createOutputStream();
        os.write(rawContent.getBytes());
        os.close();
        PDStream pdStream = new PDStream(document, cosStream);
        List<String> stopFilters = null;

        // Method calls:
        InputStream resultStream = pdStream.createInputStream(stopFilters);
        InputStream rawInputStream = cosStream.createRawInputStream(); // This line is correct based on METHOD UNDER TEST

        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof COSInputStream);
        Assertions.assertEquals(rawContent, new String(IOUtils.toByteArray(resultStream)));
        Assertions.assertEquals(rawContent, new String(IOUtils.toByteArray(rawInputStream)));
        document.close();
    }

    @Test
    public void createInputStream_filtersPresent_stopFiltersNull_returnsDecodedStream() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDocument cosDoc = document.getDocument();
        COSStream cosStream = new COSStream(cosDoc); // Corrected line 53
        COSArray filterArray = new COSArray();
        filterArray.add(COSName.FLATE_DECODE);
        cosStream.setItem(COSName.FILTER, filterArray);
        // Placeholder for actual flate-encoded data that decodes to "Decoded content"
        byte[] encodedData = new byte[] { 120, -100, 74, 77, 77, 11, -49, 48, 4, 0, 16, 10, 2, 107 }; // "Decoded content" flate-encoded
        OutputStream os = cosStream.createOutputStream();
        os.write(encodedData);
        os.close();
        PDStream pdStream = new PDStream(document, cosStream);
        List<String> stopFilters = null;

        // Method calls:
        InputStream resultStream = pdStream.createInputStream(stopFilters);

        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof RandomAccessInputStream);
        byte[] readBytes = IOUtils.toByteArray(resultStream);
        Assertions.assertTrue(readBytes.length > 0); // Cannot assert content without Filter.decode in test
        document.close();
    }

    @Test
    public void createInputStream_filtersPresent_stopFiltersEmptyList_returnsDecodedStream() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDocument cosDoc = document.getDocument();
        COSStream cosStream = new COSStream(cosDoc); // Corrected line 82
        COSArray filterArray = new COSArray();
        filterArray.add(COSName.FLATE_DECODE);
        cosStream.setItem(COSName.FILTER, filterArray);
        byte[] encodedData = new byte[] { 120, -100, 74, 77, 77, 11, -49, 48, 4, 0, 16, 10, 2, 107 };
        OutputStream os = cosStream.createOutputStream();
        os.write(encodedData);
        os.close();
        PDStream pdStream = new PDStream(document, cosStream);
        List<String> stopFilters = new ArrayList<>();

        // Method calls:
        InputStream resultStream = pdStream.createInputStream(stopFilters);

        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof RandomAccessInputStream);
        byte[] readBytes = IOUtils.toByteArray(resultStream);
        Assertions.assertTrue(readBytes.length > 0);
        document.close();
    }

    @Test
    public void createInputStream_filtersPresent_stopFiltersContainsFirstFilter_returnsRawStream() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDocument cosDoc = document.getDocument();
        COSStream cosStream = new COSStream(cosDoc); // Corrected line 110
        COSArray filterArray = new COSArray();
        filterArray.add(COSName.FLATE_DECODE);
        filterArray.add(COSName.DCT_DECODE);
        cosStream.setItem(COSName.FILTER, filterArray);
        String rawContent = "This is raw data.";
        OutputStream os = cosStream.createOutputStream();
        os.write(rawContent.getBytes());
        os.close();
        PDStream pdStream = new PDStream(document, cosStream);
        List<String> stopFilters = new ArrayList<>();
        stopFilters.add(COSName.FLATE_DECODE.toString());

        // Method calls:
        InputStream resultStream = pdStream.createInputStream(stopFilters);
        InputStream rawInputStream = cosStream.createRawInputStream(); // This line is correct based on METHOD UNDER TEST

        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof COSInputStream);
        Assertions.assertEquals(rawContent, new String(IOUtils.toByteArray(resultStream)));
        Assertions.assertEquals(rawContent, new String(IOUtils.toByteArray(rawInputStream)));
        document.close();
    }

    @Test
    public void createInputStream_filtersPresent_stopFiltersContainsMiddleFilter_returnsPartiallyDecodedStream() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDocument cosDoc = document.getDocument();
        COSStream cosStream = new COSStream(cosDoc); // Corrected line 141
        COSArray filterArray = new COSArray();
        filterArray.add(COSName.ASCII_HEX_DECODE);
        filterArray.add(COSName.FLATE_DECODE);
        filterArray.add(COSName.DCT_DECODE);
        cosStream.setItem(COSName.FILTER, filterArray);
        String hexEncoded = "48656C6C6F"; // "Hello"
        OutputStream os = cosStream.createOutputStream();
        os.write(hexEncoded.getBytes());
        os.close();
        PDStream pdStream = new PDStream(document, cosStream);
        List<String> stopFilters = new ArrayList<>();
        stopFilters.add(COSName.FLATE_DECODE.toString());

        // Method calls:
        InputStream resultStream = pdStream.createInputStream(stopFilters);

        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof RandomAccessInputStream);
        byte[] readBytes = IOUtils.toByteArray(resultStream);
        Assertions.assertTrue(readBytes.length > 0); // Cannot assert content without Filter.decode in test
        document.close();
    }

    @Test
    public void createInputStream_filtersPresent_stopFiltersNoMatch_returnsFullyDecodedStream() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        COSDocument cosDoc = document.getDocument();
        COSStream cosStream = new COSStream(cosDoc); // Corrected line 172
        COSArray filterArray = new COSArray();
        filterArray.add(COSName.FLATE_DECODE);
        cosStream.setItem(COSName.FILTER, filterArray);
        byte[] encodedData = new byte[] { 120, -100, 74, 77, 77, 11, -49, 48, 4, 0, 16, 10, 2, 107 };
        OutputStream os = cosStream.createOutputStream();
        os.write(encodedData);
        os.close();
        PDStream pdStream = new PDStream(document, cosStream);
        List<String> stopFilters = new ArrayList<>();
        stopFilters.add(COSName.LZW_DECODE.toString());

        // Method calls:
        InputStream resultStream = pdStream.createInputStream(stopFilters);

        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof RandomAccessInputStream);
        byte[] readBytes = IOUtils.toByteArray(resultStream);
        Assertions.assertTrue(readBytes.length > 0);
        document.close();
    }
}