package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDAnnotationPolygon_getPath_Test {

    private PDAnnotationPolygon annotationPolygon;

    @BeforeEach
    void setUp() {
        annotationPolygon = new PDAnnotationPolygon();
    }

    @Test
    void testGetPath_ReturnsCorrectPathArray_WhenPathIsDefined() {
        // Arrange: Create a COSArray with predefined path data
        COSArray pathArray = new COSArray();
        COSArray firstPath = new COSArray();
        firstPath.add(new COSFloat(10.0f));
        firstPath.add(new COSFloat(20.0f));
        pathArray.add(firstPath);

        COSArray secondPath = new COSArray();
        secondPath.add(new COSFloat(30.0f));
        secondPath.add(new COSFloat(40.0f));
        secondPath.add(new COSFloat(50.0f));
        secondPath.add(new COSFloat(60.0f));
        secondPath.add(new COSFloat(70.0f));
        secondPath.add(new COSFloat(80.0f));
        pathArray.add(secondPath);

        // Assuming PDAnnotationPolygon has a method to set the path array directly
        annotationPolygon.setPathArray(pathArray); // Adjust this line based on actual method

        // Act: Call the method under test
        float[][] resultPath = annotationPolygon.getPath();

        // Assert: Verify the result matches the expected path
        float[][] expectedPath = {
            {10.0f, 20.0f},
            {30.0f, 40.0f, 50.0f, 60.0f, 70.0f, 80.0f}
        };
        assertArrayEquals(expectedPath, resultPath);
    }

    @Test
    void testGetPath_ReturnsNull_WhenPathIsNotDefined() {
        // Arrange: Set the path to null
        annotationPolygon.setPathArray(null); // Adjust this line based on actual method

        // Act: Call the method under test
        float[][] resultPath = annotationPolygon.getPath();

        // Assert: Verify that the result is null
        assertNull(resultPath);
    }
}