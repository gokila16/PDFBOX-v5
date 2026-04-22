package org.apache.pdfbox.contentstream;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDFStreamEngine_transformedPoint_Test {

    @Test
    public void transformedPointWithPositiveCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // The PDFStreamEngine (and thus PDFTextStripper) needs its graphics state initialized
        // before transformedPoint can be called. This is typically done by processing a page.
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);
        
        float x = 10.0f;
        float y = 20.0f;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(10.0f, result.x, 0.001f);
        Assertions.assertEquals(20.0f, result.y, 0.001f);
    }

    @Test
    public void transformedPointWithZeroCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);

        float x = 0.0f;
        float y = 0.0f;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0.0f, result.x, 0.001f);
        Assertions.assertEquals(0.0f, result.y, 0.001f);
    }

    @Test
    public void transformedPointWithNegativeCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);

        float x = -5.5f;
        float y = -10.2f;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(-5.5f, result.x, 0.001f);
        Assertions.assertEquals(-10.2f, result.y, 0.001f);
    }

    @Test
    public void transformedPointWithLargeCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);

        float x = 1234567.89f;
        float y = 9876543.21f;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1234567.89f, result.x, 0.001f);
        Assertions.assertEquals(9876543.21f, result.y, 0.001f);
    }

    @Test
    public void transformedPointWithNaNCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);

        float x = Float.NaN;
        float y = Float.NaN;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(Float.isNaN(result.x));
        Assertions.assertTrue(Float.isNaN(result.y));
    }

    @Test
    public void transformedPointWithPositiveInfinityCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);

        float x = Float.POSITIVE_INFINITY;
        float y = Float.POSITIVE_INFINITY;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result.x);
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result.y);
    }

    @Test
    public void transformedPointWithNegativeInfinityCoordinatesAndIdentityCTM() throws Exception {
        PDFTextStripper instance = new PDFTextStripper();
        // Initialize graphics state
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);
        instance.processPage(page);

        float x = Float.NEGATIVE_INFINITY;
        float y = Float.NEGATIVE_INFINITY;
        Point2D.Float result = instance.transformedPoint(x, y);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(Float.NEGATIVE_INFINITY, result.x);
        Assertions.assertEquals(Float.NEGATIVE_INFINITY, result.y);
    }
}