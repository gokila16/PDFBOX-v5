package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Imports required to construct a PDDeviceN instance that satisfies
// the test plan's assumption about its internal state.
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFunction;
import org.apache.pdfbox.cos.COSName;

public class PDDeviceN_getAlternateColorSpace_Test {

    /**
     * Helper method to create a valid COSArray for PDDeviceN.
     * This simulates the internal 'array' being set up correctly as per the test plan's assumption.
     * The PDDeviceN constructor typically takes a COSArray. The plan's setup
     * "PDDeviceN instance = new PDDeviceN();" combined with the assumption that
     * "array.getObject(ALTERNATE_CS)" returns a valid COSBase, implies that the
     * instance must be constructed with a non-empty COSArray.
     * The default PDDeviceN() constructor creates an empty COSArray, which would
     * lead to an IndexOutOfBoundsException when ALTERNATE_CS (index 2) is accessed.
     */
    private COSArray createValidDeviceNArray() {
        COSArray array = new COSArray();
        // A DeviceN color space array typically looks like:
        // [/DeviceN [names] alternate_colorspace tint_transform]
        // PDDeviceN.ALTERNATE_CS is at index 2.
        array.add(COSName.DEVICEN); // [0] - Color space type (e.g., /DeviceN)
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("SpotColor1"));
        array.add(names); // [1] - Array of names of the colorants
        array.add(COSName.DEVICERGB); // [2] - Alternate color space (e.g., /DeviceRGB)
        // The plan assumes this will be a valid COSBase that PDColorSpace.create can handle.
        array.add(new COSFunction(new COSDictionary())); // [3] - Tint transform function (dummy for this test)
        return array;
    }

    @Test
    public void getAlternateColorSpaceInitializesOnFirstCall() throws IOException {
        // Setup: PDDeviceN instance = new PDDeviceN();
        // As per the assumption in the test plan, the internal 'array' and 'ALTERNATE_CS'
        // must be set up such that 'array.getObject(ALTERNATE_CS)' returns a valid COSBase.
        // To satisfy this assumption with the actual PDDeviceN class, we must provide a valid COSArray
        // to its constructor, as the default constructor creates an empty array leading to an error.
        PDDeviceN instance = new PDDeviceN(createValidDeviceNArray());

        // Method calls:
        PDColorSpace result = instance.getAlternateColorSpace();

        // Assertions:
        Assertions.assertNotNull(result);
        // Additional assertion for meaningfulness, as per rule 14.
        // Since we used COSName.DEVICERGB as the alternate, it should be a PDDeviceRGB instance.
        Assertions.assertTrue(result instanceof PDDeviceRGB);
    }

    @Test
    public void getAlternateColorSpaceReturnsCachedValueOnSubsequentCalls() throws IOException {
        // Setup: PDDeviceN instance = new PDDeviceN();
        // As per the assumption in the test plan, the internal 'array' and 'ALTERNATE_CS'
        // must be set up such that 'array.getObject(ALTERNATE_CS)' returns a valid COSBase.
        // To satisfy this assumption with the actual PDDeviceN class, we must provide a valid COSArray
        // to its constructor, as the default constructor creates an empty array leading to an error.
        PDDeviceN instance = new PDDeviceN(createValidDeviceNArray());

        // Method calls:
        PDColorSpace firstResult = instance.getAlternateColorSpace();
        PDColorSpace secondResult = instance.getAlternateColorSpace();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}