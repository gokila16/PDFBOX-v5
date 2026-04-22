package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDRectangle_createRetranslatedRectangle_Test {

    private static final float DELTA = 0.0001f;

    @Test
    void standardRectangleTranslatedToOrigin() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100f);
        instance.setLowerLeftY(100f);
        instance.setUpperRightX(400f);
        instance.setUpperRightY(400f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(300f, result.getUpperRightX(), DELTA);
        assertEquals(300f, result.getUpperRightY(), DELTA);
    }

    @Test
    void rectangleAlreadyAtOrigin() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(0f);
        instance.setLowerLeftY(0f);
        instance.setUpperRightX(200f);
        instance.setUpperRightY(300f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(200f, result.getUpperRightX(), DELTA);
        assertEquals(300f, result.getUpperRightY(), DELTA);
    }

    @Test
    void rectangleWithNegativeLowerLeftCoordinates() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(-50f);
        instance.setLowerLeftY(-100f);
        instance.setUpperRightX(150f);
        instance.setUpperRightY(200f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(200f, result.getUpperRightX(), DELTA);
        assertEquals(300f, result.getUpperRightY(), DELTA);
    }

    @Test
    void zeroWidthRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100f);
        instance.setLowerLeftY(100f);
        instance.setUpperRightX(100f);
        instance.setUpperRightY(200f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(0f, result.getUpperRightX(), DELTA);
        assertEquals(100f, result.getUpperRightY(), DELTA);
    }

    @Test
    void zeroHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100f);
        instance.setLowerLeftY(100f);
        instance.setUpperRightX(200f);
        instance.setUpperRightY(100f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(100f, result.getUpperRightX(), DELTA);
        assertEquals(0f, result.getUpperRightY(), DELTA);
    }

    @Test
    void zeroWidthAndHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100f);
        instance.setLowerLeftY(100f);
        instance.setUpperRightX(100f);
        instance.setUpperRightY(100f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(0f, result.getUpperRightX(), DELTA);
        assertEquals(0f, result.getUpperRightY(), DELTA);
    }

    @Test
    void negativeWidthAndHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(400f);
        instance.setLowerLeftY(400f);
        instance.setUpperRightX(100f);
        instance.setUpperRightY(100f);
        PDRectangle result = instance.createRetranslatedRectangle();
        assertEquals(0f, result.getLowerLeftX(), DELTA);
        assertEquals(0f, result.getLowerLeftY(), DELTA);
        assertEquals(-300f, result.getUpperRightX(), DELTA);
        assertEquals(-300f, result.getUpperRightY(), DELTA);
    }
}