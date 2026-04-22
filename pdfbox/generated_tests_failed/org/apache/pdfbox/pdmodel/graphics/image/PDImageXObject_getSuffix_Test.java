package org.apache.pdfbox.pdmodel.graphics.image;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDImageXObject_getSuffix_Test {

    @Test
    public void testWithEmptyFiltersList() throws Exception {
        // Scenario: Verifies that "png" is returned when the filters list is empty.
        // Covers branches: Branch 1
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertEquals("png", result);
    }

    @Test
    public void testWithDctDecodeFilter() throws Exception {
        // Scenario: Verifies that "jpg" is returned when the filters list contains COSName.DCT_DECODE.
        // Covers branches: Branch 1 (false), Branch 2
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        filters.add(COSName.DCT_DECODE);
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertEquals("jpg", result);
    }

    @Test
    public void testWithJpxDecodeFilter() throws Exception {
        // Scenario: Verifies that "jpx" is returned when the filters list contains COSName.JPX_DECODE.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        filters.add(COSName.JPX_DECODE);
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertEquals("jpx", result);
    }

    @Test
    public void testWithCcittFaxDecodeFilter() throws Exception {
        // Scenario: Verifies that "tiff" is returned when the filters list contains COSName.CCITTFAX_DECODE.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (false), Branch 4
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        filters.add(COSName.CCITTFAX_DECODE);
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertEquals("tiff", result);
    }

    @Test
    public void testWithFlateDecodeFilter() throws Exception {
        // Scenario: Verifies that "png" is returned when the filters list contains COSName.FLATE_DECODE.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (false), Branch 4 (false), Branch 5
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        filters.add(COSName.FLATE_DECODE);
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertEquals("png", result);
    }

    @Test
    public void testWithJbig2DecodeFilter() throws Exception {
        // Scenario: Verifies that "jb2" is returned when the filters list contains COSName.JBIG2_DECODE.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (false), Branch 4 (false), Branch 5 (false), Branch 6
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        filters.add(COSName.JBIG2_DECODE);
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertEquals("jb2", result);
    }

    @Test
    public void testWithNullFilter() throws Exception {
        // Scenario: Verifies that null is returned when the filters list contains a null COSName, leading to no matching filter.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (false), Branch 4 (false), Branch 5 (false), Branch 6 (false), Branch 7
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getScratchFile());
        PDResources resources = new PDResources();
        PDImageXObject image = new PDImageXObject(new PDStream(cosStream), resources);
        List<COSName> filters = new ArrayList<>();
        filters.add(null); // Adding null to the list to bypass all specific COSName checks
        image.getStream().setFilters(filters);
        // Method calls:
        String result = image.getSuffix();
        // Assertions:
        Assertions.assertNull(result);
    }
}