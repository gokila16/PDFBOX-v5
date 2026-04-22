package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceNProcess_getColorSpace_Test {

    private COSDictionary dictionary = new COSDictionary();

    @Test
    public void happyPathTestGetColorSpace() throws IOException {
        COSArray cosColorSpace = new COSArray(); // Assuming COSArray is a valid color space
        dictionary.setItem(COSName.COLORSPACE, cosColorSpace);
        PDDeviceNProcess instance = new PDDeviceNProcess(dictionary); // Pass the dictionary to the constructor
        PDColorSpace colorSpace = instance.getColorSpace();
        Assertions.assertNotNull(colorSpace);
    }

    @Test
    public void nullColorSpaceTestGetColorSpace() throws IOException {
        PDDeviceNProcess instance = new PDDeviceNProcess(dictionary); // Pass the dictionary to the constructor
        PDColorSpace colorSpace = instance.getColorSpace();
        Assertions.assertNull(colorSpace);
    }

    @Test
    public void ioExceptionTestGetColorSpace() throws Exception {
        dictionary.setItem(COSName.COLORSPACE, new COSArray()); // Set an empty COSArray to trigger IOException
        PDDeviceNProcess instance = new PDDeviceNProcess(dictionary); // Pass the dictionary to the constructor
        Assertions.assertThrows(IOException.class, () -> instance.getColorSpace());
    }
}