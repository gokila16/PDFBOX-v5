package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;

public class PDDeviceN_getAlternateColorSpace_Test
{
    @Test
    void getAlternateColorSpace_initialCall_createsAndReturnsColorSpace() throws IOException
    {
        // Setup:
        // The previous test failed because new PDDeviceN() likely initializes its internal
        // COSArray such that array.getObject(ALTERNATE_CS) returns null, leading to an IOException
        // in PDColorSpace.create(null).
        // To fix this, we need to construct PDDeviceN with a valid COSArray that specifies
        // a valid alternate color space. A DeviceN color space is defined by an array:
        // [/DeviceN [names] alternate_colorspace tint_transform]
        // The alternate_colorspace is at index 2.
        COSArray deviceNArray = new COSArray();
        deviceNArray.add(COSName.DEVICEN); // Type of color space
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("SpotColor1")); // Example spot color name
        deviceNArray.add(names); // Array of tint names
        deviceNArray.add(COSName.DEVICERGB); // The alternate color space (e.g., DeviceRGB)
        deviceNArray.add(COSNull.NULL); // Tint transform function (can be null for simplicity)

        PDDeviceN instance = new PDDeviceN(deviceNArray); // Corrected: Use constructor with COSArray

        // Method calls:
        PDColorSpace result = instance.getAlternateColorSpace();

        // Assertions:
        Assertions.assertNotNull(result);
        // A more specific assertion (e.g., checking the type of PDColorSpace) would require
        // knowledge of the exact COSBase returned by `array.getObject(ALTERNATE_CS)` and
        // the specific PDColorSpace subclass it maps to, which is not available.
    }

    @Test
    void getAlternateColorSpace_subsequentCall_returnsCachedColorSpace() throws IOException
    {
        // Setup:
        // Similar to the previous test, ensure PDDeviceN is initialized with a valid
        // alternate color space to prevent IOException on the first call.
        COSArray deviceNArray = new COSArray();
        deviceNArray.add(COSName.DEVICEN);
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("SpotColor2"));
        deviceNArray.add(names);
        deviceNArray.add(COSName.DEVICECMYK); // Another valid alternate color space
        deviceNArray.add(COSNull.NULL);

        PDDeviceN instance = new PDDeviceN(deviceNArray); // Corrected: Use constructor with COSArray

        // First call to initialize `alternateColorSpace` successfully.
        PDColorSpace firstResult = instance.getAlternateColorSpace();

        // Method calls:
        PDColorSpace secondResult = instance.getAlternateColorSpace();

        // Assertions:
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }

    @Test
    void getAlternateColorSpace_initialCall_throwsIOException() throws IOException
    {
        // Setup:
        // To make this test pass, we need a PDDeviceN instance whose internal array
        // causes PDColorSpace.create to throw an IOException. This can be achieved
        // by explicitly setting the alternate color space entry to COSNull.NULL.
        COSArray deviceNArray = new COSArray();
        deviceNArray.add(COSName.DEVICEN);
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("SpotColor3"));
        deviceNArray.add(names);
        deviceNArray.add(COSNull.NULL); // Explicitly set alternate color space to COSNull
        deviceNArray.add(COSNull.NULL); // Tint transform function

        PDDeviceN instance = new PDDeviceN(deviceNArray); // Corrected: Use constructor with COSArray

        // Method calls:
        // The method call is wrapped in a lambda for assertThrows.
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getAlternateColorSpace());
    }
}