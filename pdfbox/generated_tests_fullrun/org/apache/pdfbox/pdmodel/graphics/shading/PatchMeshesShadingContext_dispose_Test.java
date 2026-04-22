package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.awt.color.ColorSpace;

public class PatchMeshesShadingContext_dispose_Test {

    @Test
    void disposeExecutesSuccessfully() throws Exception {
        // Setup:
        // Instantiate PDShadingType6 with a dummy COSDictionary
        COSDictionary cosDictionary = new COSDictionary();
        
        // FIX: The original COSDictionary was empty.
        // The ShadingContext constructor calls PDShading.getColorSpace(), which in turn
        // tries to create a PDColorSpace from the dictionary's /ColorSpace entry.
        // If the entry is missing or null, PDColorSpace.create(null) is called,
        // which throws "Expected a name or array but got: null".
        // We need to add a valid ColorSpace entry to the dictionary to prevent this.
        // "DeviceRGB" is a standard and simple color space name.
        cosDictionary.setItem(COSName.getPDFName("ColorSpace"), COSName.getPDFName("DeviceRGB"));
        
        PDShadingType6 pdShadingType6 = new PDShadingType6(cosDictionary);

        // Instantiate ColorModel (e.g., a simple DirectColorModel)
        // Using a common sRGB color space for simplicity
        ColorSpace sRGB = ColorSpace.getInstance(ColorSpace.CS_sRGB);
        ColorModel colorModel = new DirectColorModel(sRGB, 32, 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000, false, 3);

        // Instantiate AffineTransform (e.g., identity transform)
        AffineTransform affineTransform = new AffineTransform();

        // Instantiate Matrix (e.g., identity matrix)
        Matrix matrix = new Matrix();

        // Instantiate Rectangle (e.g., a small rectangle)
        Rectangle rectangle = new Rectangle(0, 0, 10, 10);

        // Construct Type6ShadingContext with the required arguments
        PatchMeshesShadingContext receiver = new Type6ShadingContext(
                pdShadingType6,
                colorModel,
                affineTransform,
                matrix,
                rectangle
        );

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> receiver.dispose());
    }
}