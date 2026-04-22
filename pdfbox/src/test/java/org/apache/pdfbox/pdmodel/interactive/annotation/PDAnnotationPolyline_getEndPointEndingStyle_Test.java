package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

import java.io.IOException;

public class PDAnnotationPolyline_getEndPointEndingStyle_Test {

    @Test
    void testPolylineCreation() throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDAnnotationPolyline polyline = new PDAnnotationPolyline();
            polyline.setAnnotationName("TestPolyline");
            
            // A polyline requires at least two points
            float[] firstPoint = {100, 100};
            float[] secondPoint = {200, 200};
            float[] thirdPoint = {150, 300};

            COSArray vertices = new COSArray();
            vertices.add(firstPoint[0]);
            vertices.add(firstPoint[1]);
            vertices.add(secondPoint[0]);
            vertices.add(secondPoint[1]);
            vertices.add(thirdPoint[0]);
            vertices.add(thirdPoint[1]);
            
            polyline.setVertices(vertices);

            assertEquals("TestPolyline", polyline.getAnnotationName());
            assertNotNull(polyline.getCOSObject());
            assertTrue(polyline.getCOSObject() instanceof COSDictionary);
            assertEquals(COSName.POLYLINE, polyline.getCOSObject().getItem(COSName.SUBTYPE));
            
            COSArray retrievedVertices = polyline.getVertices();
            assertNotNull(retrievedVertices);
            
            // Corrected: Use toFloatArray() instead of hallucinated size() and getFloat()
            float[] floatArray = retrievedVertices.toFloatArray();
            assertNotNull(floatArray);
            assertEquals(6, floatArray.length);
            assertEquals(100f, floatArray[0]);
            assertEquals(100f, floatArray[1]);
            assertEquals(200f, floatArray[2]);
            assertEquals(200f, floatArray[3]);
            assertEquals(150f, floatArray[4]);
            assertEquals(300f, floatArray[5]);
        }
    }

    @Test
    void testPolylineWithExistingDictionary() throws Exception {
        COSDictionary dict = new COSDictionary();
        dict.setName(COSName.SUBTYPE, COSName.POLYLINE.getName());
        dict.setString(COSName.NM, "AnotherPolyline");

        PDAnnotationPolyline polyline = new PDAnnotationPolyline(dict);
        assertEquals("AnotherPolyline", polyline.getAnnotationName());
        assertEquals(COSName.POLYLINE, polyline.getCOSObject().getItem(COSName.SUBTYPE));
    }
}