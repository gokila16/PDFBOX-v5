package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.graphics.image.PDInlineImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDInlineImage_getSuffix_Test {

    @Test
    void getSuffix_filtersIsNull_returnsPng() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = (List<String>) null;
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("png", result);
    }

    @Test
    void getSuffix_filtersIsEmpty_returnsPng() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = Collections.emptyList();
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("png", result);
    }

    @Test
    void getSuffix_filtersContainsDCTDecode_returnsJpg() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = List.of(COSName.DCT_DECODE.getName());
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("jpg", result);
    }

    @Test
    void getSuffix_filtersContainsDCTDecodeAbbreviation_returnsJpg() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = List.of(COSName.DCT_DECODE_ABBREVIATION.getName());
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("jpg", result);
    }

    @Test
    void getSuffix_filtersContainsCCITTFaxDecode_returnsTiff() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = List.of(COSName.CCITTFAX_DECODE.getName());
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("tiff", result);
    }

    @Test
    void getSuffix_filtersContainsCCITTFaxDecodeAbbreviation_returnsTiff() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = List.of(COSName.CCITTFAX_DECODE_ABBREVIATION.getName());
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("tiff", result);
    }

    @Test
    void getSuffix_filtersContainsOtherFilter_returnsPng() throws Exception {
        COSDictionary parameters = new COSDictionary();
        InputStream imageData = new ByteArrayInputStream(new byte[0]);
        List<String> filters = List.of("FlateDecode"); // A common filter not explicitly handled
        int bitsPerComponent = 1;
        PDColorSpace colorSpace = new PDDeviceGray();
        PDInlineImage image = new PDInlineImage(parameters, imageData, filters, bitsPerComponent, colorSpace);

        String result = image.getSuffix();

        Assertions.assertEquals("png", result);
    }
}