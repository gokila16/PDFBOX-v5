package org.apache.pdfbox.contentstream;

import java.awt.geom.Point2D;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDFStreamEngine_transformedPoint_Test {

    @Test
    public void transformPointWithValidInputs() throws Exception {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public PDGraphicsState getGraphicsState() {
                PDPage page = new PDPage(new PDRectangle());
                PDGraphicsState graphicsState = new PDGraphicsState(page.getCropBox());
                Matrix matrix = new Matrix();
                graphicsState.setCurrentTransformationMatrix(matrix);
                return graphicsState;
            }
        };

        float x = 1.0f;
        float y = 2.0f;
        Point2D.Float point = instance.transformedPoint(x, y);

        Assertions.assertNotNull(point);
        float expectedX = 1.0f; // Replace with expected transformed x
        float expectedY = 2.0f; // Replace with expected transformed y
        Assertions.assertEquals(expectedX, point.x);
        Assertions.assertEquals(expectedY, point.y);
    }

    @Test
    public void transformPointWithNullGraphicsState() throws Exception {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public PDGraphicsState getGraphicsState() {
                return null;
            }
        };

        float x = 1.0f;
        float y = 2.0f;

        Assertions.assertThrows(NullPointerException.class, () -> instance.transformedPoint(x, y));
    }

    @Test
    public void transformPointWithNullTransformationMatrix() throws Exception {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public PDGraphicsState getGraphicsState() {
                PDPage page = new PDPage(new PDRectangle());
                PDGraphicsState graphicsState = new PDGraphicsState(page.getCropBox());
                graphicsState.setCurrentTransformationMatrix(null);
                return graphicsState;
            }
        };

        float x = 1.0f;
        float y = 2.0f;

        Assertions.assertThrows(NullPointerException.class, () -> instance.transformedPoint(x, y));
    }
}