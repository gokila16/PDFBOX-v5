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
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Added import for PDRectangle

public class PDRectangle_toGeneralPath_Test {

    @Test
    public void testToGeneralPathHappyPath() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(1.0f);
        instance.setLowerLeftY(1.0f);
        instance.setUpperRightX(3.0f);
        instance.setUpperRightY(3.0f);
        GeneralPath path = instance.toGeneralPath();
        Assertions.assertNotNull(path);
        Point2D currentPoint = path.getCurrentPoint();
        Assertions.assertEquals(4, currentPoint.getBounds().getBounds().getPointCount());
    }

    @Test
    public void testToGeneralPathNegativeCoordinates() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(-2.0f);
        instance.setLowerLeftY(-2.0f);
        instance.setUpperRightX(1.0f);
        instance.setUpperRightY(1.0f);
        GeneralPath path = instance.toGeneralPath();
        Assertions.assertNotNull(path);
        Point2D currentPoint = path.getCurrentPoint();
        Assertions.assertEquals(4, currentPoint.getBounds().getBounds().getPointCount());
    }

    @Test
    public void testToGeneralPathZeroArea() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(0.0f);
        instance.setLowerLeftY(0.0f);
        instance.setUpperRightX(0.0f);
        instance.setUpperRightY(0.0f);
        GeneralPath path = instance.toGeneralPath();
        Assertions.assertNotNull(path);
        Point2D currentPoint = path.getCurrentPoint();
        Assertions.assertEquals(0, currentPoint.getBounds().getBounds().getPointCount());
    }
}