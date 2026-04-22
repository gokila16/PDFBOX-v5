package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceN_toRGBImage_Test {

    @Test
    void toRGBImageWithNonNullAttributes() throws IOException {
        // Setup
        // Create a minimal valid COSArray for PDDeviceN constructor
        COSArray deviceNArray = new COSArray();
        deviceNArray.add(COSName.DEVICEN); // Element 0: /DeviceN
        COSArray colorantNames = new COSArray();
        colorantNames.add(COSName.getPDFName("SpotColor1")); // Add at least one colorant name
        deviceNArray.add(colorantNames); // Element 1: Array of colorant names
        deviceNArray.add(COSNull.NULL); // Element 2: Tint transform function (can be null for this test)
        deviceNArray.add(COSName.DEVICERGB); // Element 3: Alternate color space
        PDDeviceN instance = new PDDeviceN(deviceNArray);

        COSDictionary cosDictionary = new COSDictionary();
        PDDeviceNAttributes attributes = new PDDeviceNAttributes(cosDictionary);
        instance.setAttributes(attributes);
        BufferedImage bufferedImage = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        WritableRaster raster = bufferedImage.getRaster();

        // Method calls
        BufferedImage resultImage = instance.toRGBImage(raster);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(10, resultImage.getWidth());
        Assertions.assertEquals(10, resultImage.getHeight());
    }

    @Test
    void toRGBImageWithNullAttributes() throws IOException {
        // Setup
        // The previous test used 'new PDDeviceN()' which creates an empty internal COSArray,
        // leading to a NullPointerException when getColorantNames tries to access array.getObject(1).
        // We need to provide a minimal valid COSArray structure to the PDDeviceN constructor.
        COSArray deviceNArray = new COSArray();
        deviceNArray.add(COSName.DEVICEN); // Element 0: /DeviceN
        COSArray colorantNames = new COSArray();
        // Add at least one colorant name to prevent issues if the tint transform expects it
        colorantNames.add(COSName.getPDFName("SpotColor1")); 
        deviceNArray.add(colorantNames); // Element 1: Array of colorant names (this is what getColorantNames expects)
        deviceNArray.add(COSNull.NULL); // Element 2: Tint transform function (can be null for this test)
        deviceNArray.add(COSName.DEVICERGB); // Element 3: Alternate color space
        PDDeviceN instance = new PDDeviceN(deviceNArray);
        // The 'attributes' field remains null by default after construction.
        BufferedImage bufferedImage = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        WritableRaster raster = bufferedImage.getRaster();

        // Method calls
        BufferedImage resultImage = instance.toRGBImage(raster);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(10, resultImage.getWidth());
        Assertions.assertEquals(10, resultImage.getHeight());
    }
}