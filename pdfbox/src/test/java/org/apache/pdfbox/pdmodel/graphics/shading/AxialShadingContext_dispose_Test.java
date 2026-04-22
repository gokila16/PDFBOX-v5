package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName; // This import is necessary to fix the error

public class AxialShadingContext_dispose_Test {

    @Test
    void disposeExecutesSuccessfully() throws Exception {
        // The original error was an IOException: "Expected a name or array but got: null"
        // This occurred because the COSDictionary passed to PDShadingType2 was empty.
        // An empty dictionary means it lacked the required /CS (ColorSpace) entry.
        // When PDShading.getColorSpace() was called, it attempted to retrieve the /CS entry,
        // found it to be null, and then passed this null value to PDColorSpace.create().
        // The PDColorSpace.create(null) method explicitly throws an IOException.
        //
        // To fix this:
        // 1. Create a COSDictionary.
        // 2. Add a /CS entry to the dictionary with a valid color space (e.g., /DeviceRGB).
        //    This requires using COSName for both the key and the value.
        // 3. Use this populated dictionary to construct PDShadingType2.
        COSDictionary shadingDict = new COSDictionary();
        shadingDict.setItem(COSName.CS, COSName.DEVICERGB); // Set a valid color space

        PDShadingType2 shading = new PDShadingType2(shadingDict);

        AxialShadingContext instance = new AxialShadingContext(shading, ColorModel.getRGBdefault(), new AffineTransform(), (Matrix) null, new Rectangle(0, 0, 100, 100));

        // Method calls: instance.dispose();
        // Assertions: assertDoesNotThrow(() -> instance.dispose());
        assertDoesNotThrow(() -> instance.dispose());
    }
}