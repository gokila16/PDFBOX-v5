package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;

public class PDDeviceN_toRGB_Test {

    @Test
    void toRGBWithAttributesPath() throws IOException {
        // Setup:
        COSArray array = new COSArray();
        // A DeviceN color space array requires at least 4 elements:
        // [/DeviceN <names> <alternate_colorspace> <tint_transform_function> (optional <attributes_dictionary>)]
        array.add(COSName.DEVICEN); // 0: /DeviceN
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("MySpotColor")); // Example colorant name
        array.add(names); // 1: names array
        array.add(COSName.DEVICERGB); // 2: alternate color space (e.g., /DeviceRGB)
        PDFunction tintTransformFunction = new PDFunction(new COSDictionary()); // 3: tint transform function
        array.add(tintTransformFunction);
        array.add(new COSDictionary()); // 4: attributes dictionary (ensures 'attributes' is not null)

        PDDeviceN instance = new PDDeviceN(array); // Corrected: array is now populated
        float[] value = new float[0];

        // Method calls:
        float[] result = instance.toRGB(value);

        // Assertions:
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, result);
    }

    @Test
    void toRGBWithTintTransformPath() throws IOException {
        // Setup:
        COSArray array = new COSArray();
        // A DeviceN color space array without attributes:
        // [/DeviceN <names> <alternate_colorspace> <tint_transform_function>]
        array.add(COSName.DEVICEN); // 0: /DeviceN
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("MySpotColor")); // Example colorant name
        array.add(names); // 1: names array
        array.add(COSName.DEVICERGB); // 2: alternate color space (e.g., /DeviceRGB)
        PDFunction tintTransformFunction = new PDFunction(new COSDictionary()); // 3: tint transform function
        array.add(tintTransformFunction); // Ensures 'tintTransform' is not null and 'attributes' is null

        PDDeviceN instance = new PDDeviceN(array); // Corrected: use constructor with populated COSArray
        float[] value = new float[0];

        // Method calls:
        float[] result = instance.toRGB(value);

        // Assertions:
        Assertions.assertArrayEquals(new float[]{0.0f, 1.0f, 0.0f}, result);
    }
}