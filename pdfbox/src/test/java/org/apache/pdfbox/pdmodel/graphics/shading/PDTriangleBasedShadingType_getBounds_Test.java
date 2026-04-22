package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDTriangleBasedShadingTypeTest {

    @Test
    void testEnumValues() throws Exception {
        // Reference PDTriangleBasedShadingType as a type
        PDTriangleBasedShadingType type4 = PDTriangleBasedShadingType.TYPE4;
        PDTriangleBasedShadingType type5 = PDTriangleBasedShadingType.TYPE5;

        assertNotNull(type4);
        assertNotNull(type5);

        // Reference PDTriangleBasedShadingType via static method call
        PDTriangleBasedShadingType[] allTypes = PDTriangleBasedShadingType.values();
        assertNotNull(allTypes);
    }

    @Test
    void testValueOf() throws Exception {
        // Reference PDTriangleBasedShadingType via static method call
        PDTriangleBasedShadingType type = PDTriangleBasedShadingType.valueOf("TYPE4");
        assertNotNull(type);
    }
}