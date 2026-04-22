package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;
import java.lang.NullPointerException;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

public class PDShadingType1_setMatrix_Test {

    // Assuming PDShadingType1 and COSDictionary are available in the classpath
    // and PDShadingType1 has a constructor like PDShadingType1(COSDictionary cosObject)
    // For the purpose of this test, we pass null for COSDictionary as specified.

    @Test
    public void setMatrixWithNonNullTransform() throws Exception {
        // Setup
        // The original test passed null for COSDictionary, which caused a NullPointerException
        // when PDShadingType1.getCOSObject() was called internally by setMatrix.
        // We need to provide a valid COSDictionary object for the PDShadingType1 instance.
        PDShadingType1 instance = new PDShadingType1(new COSDictionary());
        AffineTransform transform = new AffineTransform();

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setMatrix(transform));
    }

    @Test
    public void setMatrixWithNullTransform() throws Exception {
        // Setup
        // Similar to the above, ensure the PDShadingType1 instance has a valid COSDictionary
        // so that the NullPointerException, if any, comes from the 'transform' parameter
        // as intended by this test, not from the internal state of PDShadingType1.
        PDShadingType1 instance = new PDShadingType1(new COSDictionary());

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(null));
    }
}