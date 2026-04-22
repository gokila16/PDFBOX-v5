package com.example.fdf.test;

import com.example.fdf.FDFAnnotationPolygon;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FDFAnnotationPolygonTest {

    @Test
    void testInstantiationAndTypeReference() throws Exception {
        // Reference FDFAnnotationPolygon as a type
        FDFAnnotationPolygon polygon;

        // Reference FDFAnnotationPolygon as a constructor call
        polygon = new FDFAnnotationPolygon();

        assertNotNull(polygon, "FDFAnnotationPolygon object should not be null after instantiation.");
        // Further assertions could be added here if FDFAnnotationPolygon has accessible properties
        // For example, if it has a getPoints() method:
        // assertTrue(polygon.getPoints().isEmpty(), "Newly created polygon should have no points by default.");
    }

    @Test
    void testAnotherReference() throws Exception {
        FDFAnnotationPolygon anotherPolygon = new FDFAnnotationPolygon(); // Type and constructor reference
        assertNotNull(anotherPolygon);
    }
}