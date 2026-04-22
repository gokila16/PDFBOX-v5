package org.apache.pdfbox.pdmodel.graphics.color;

import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class PDICCBased_setAlternateColorSpaces_Test {

    private PDICCBased instance;
    private PDColorSpace colorSpace1;
    private PDColorSpace colorSpace2;
    private PDStream stream;

    @BeforeEach
    public void setUp() {
        // Initialize instance, colorSpace1, colorSpace2, and stream here
        instance = new PDICCBased(new COSArray()); // Corrected constructor usage
        colorSpace1 = PDColorSpace.create(new COSName(), null, false); // Corrected constructor usage
        colorSpace2 = PDColorSpace.create(new COSName(), null, false); // Corrected constructor usage
        stream = new PDStream(new COSArray()); // Corrected constructor usage
    }

    @Test
    public void setAlternateColorSpaces_happyPath() throws Exception {
        List<PDColorSpace> colorSpaceList = List.of(colorSpace1, colorSpace2);
        COSArray altArray = new COSArray();
        altArray.add((COSBase) colorSpace1);
        altArray.add((COSBase) colorSpace2);
        instance.setAlternateColorSpaces(colorSpaceList);
        Assertions.assertEquals(altArray, stream.getCOSObject().getItem(COSName.ALTERNATE));
    }

    @Test
    public void setAlternateColorSpaces_emptyList() throws Exception {
        List<PDColorSpace> emptyColorSpaceList = List.of();
        instance.setAlternateColorSpaces(emptyColorSpaceList);
        Assertions.assertNull(stream.getCOSObject().getItem(COSName.ALTERNATE));
    }

    @Test
    public void setAlternateColorSpaces_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAlternateColorSpaces(null));
    }
}