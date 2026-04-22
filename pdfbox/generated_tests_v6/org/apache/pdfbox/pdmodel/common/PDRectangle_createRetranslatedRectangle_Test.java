package org.apache.pdfbox.pdmodel.common;

import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Added import for PDRectangle

public class PDRectangle_createRetranslatedRectangle_Test {

    private PDRectangle instance;

    @BeforeEach
    public void setUp() {
        instance = new PDRectangle();
    }

    @Test
    public void createRetranslatedRectangle_happyPath() throws Exception {
        PDRectangle retval = instance.createRetranslatedRectangle();
        Assertions.assertEquals(0, retval.getLowerLeftX());
        Assertions.assertEquals(0, retval.getLowerLeftY());
        Assertions.assertEquals(instance.getWidth(), retval.getUpperRightX());
        Assertions.assertEquals(instance.getHeight(), retval.getUpperRightY());
    }

    @Test
    public void createRetranslatedRectangle_edgeCase() throws Exception {
        instance.setUpperRightX(0);
        instance.setUpperRightY(0);
        PDRectangle retval = instance.createRetranslatedRectangle();
        Assertions.assertEquals(0, retval.getLowerLeftX());
        Assertions.assertEquals(0, retval.getLowerLeftY());
        Assertions.assertEquals(0, retval.getUpperRightX());
        Assertions.assertEquals(0, retval.getUpperRightY());
    }

    @Test
    public void createRetranslatedRectangle_nullInstance() throws Exception {
        PDRectangle instance = null; // TODO: Handle null instance
        Assertions.assertThrows(NullPointerException.class, () -> instance.createRetranslatedRectangle());
    }
}