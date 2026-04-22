package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDTriangleBasedShadingTypeTest {

    @Test
    void testShadingTypeValues() throws Exception {
        // Reference PDTriangleBasedShadingType as a type
        PDTriangleBasedShadingType type6 = PDTriangleBasedShadingType.TYPE6;
        PDTriangleBasedShadingType type7 = PDTriangleBasedShadingType.TYPE7;

        assertNotNull(type6);
        assertNotNull(type7);

        assertEquals(6, type6.getShadingType());
        assertEquals(7, type7.getShadingType());
    }

    @Test
    void testByValue() throws Exception {
        // Reference PDTriangleBasedShadingType using a static method call
        assertEquals(PDTriangleBasedShadingType.TYPE6, PDTriangleBasedShadingType.byValue(6));
        assertEquals(PDTriangleBasedShadingType.TYPE7, PDTriangleBasedShadingType.byValue(7));
        assertNull(PDTriangleBasedShadingType.byValue(0)); // Test an invalid value
        assertNull(PDTriangleBasedShadingType.byValue(5)); // Test an invalid value
        assertNull(PDTriangleBasedShadingType.byValue(8)); // Test an invalid value
    }

    @Test
    void testAllEnumValuesExist() throws Exception {
        // Reference PDTriangleBasedShadingType as a type in an array
        PDTriangleBasedShadingType[] allTypes = PDTriangleBasedShadingType.values();
        assertEquals(2, allTypes.length); // Assuming only TYPE6 and TYPE7 exist
        assertEquals(PDTriangleBasedShadingType.TYPE6, allTypes[0]);
        assertEquals(PDTriangleBasedShadingType.TYPE7, allTypes[1]);
    }
}