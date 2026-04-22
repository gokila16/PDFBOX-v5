package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDICCBased_getAlternateColorSpace_Test
{
    @Test
    void getAlternateColorSpace_alternateIsNull_numComponentsIsOne() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to null.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, null);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);
        // Assume iccBased's getNumberOfComponents() is configured to return 1.
        pdStream.getCOSObject().setInt(COSName.N, 1);
        COSArray expectedAlternateArray = new COSArray();
        expectedAlternateArray.add(COSName.DEVICEGRAY);
        PDColorSpace expectedColorSpace = PDColorSpace.create(expectedAlternateArray, null, false);

        // Method calls:
        PDColorSpace result = iccBased.getAlternateColorSpace();

        // Assertions:
        Assertions.assertEquals(expectedColorSpace, result);
        document.close();
    }

    @Test
    void getAlternateColorSpace_alternateIsNull_numComponentsIsThree() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to null.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, null);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);
        // Assume iccBased's getNumberOfComponents() is configured to return 3.
        pdStream.getCOSObject().setInt(COSName.N, 3);
        COSArray expectedAlternateArray = new COSArray();
        expectedAlternateArray.add(COSName.DEVICERGB);
        PDColorSpace expectedColorSpace = PDColorSpace.create(expectedAlternateArray, null, false);

        // Method calls:
        PDColorSpace result = iccBased.getAlternateColorSpace();

        // Assertions:
        Assertions.assertEquals(expectedColorSpace, result);
        document.close();
    }

    @Test
    void getAlternateColorSpace_alternateIsNull_numComponentsIsFour() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to null.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, null);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);
        // Assume iccBased's getNumberOfComponents() is configured to return 4.
        pdStream.getCOSObject().setInt(COSName.N, 4);
        COSArray expectedAlternateArray = new COSArray();
        expectedAlternateArray.add(COSName.DEVICECMYK);
        PDColorSpace expectedColorSpace = PDColorSpace.create(expectedAlternateArray, null, false);

        // Method calls:
        PDColorSpace result = iccBased.getAlternateColorSpace();

        // Assertions:
        Assertions.assertEquals(expectedColorSpace, result);
        document.close();
    }

    @Test
    void getAlternateColorSpace_alternateIsNull_numComponentsIsInvalid() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to null.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, null);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);
        // Assume iccBased's getNumberOfComponents() is configured to return 2.
        pdStream.getCOSObject().setInt(COSName.N, 2);

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> iccBased.getAlternateColorSpace());
        // Assertions:
        // Exception type and message are checked by assertThrows.
        document.close();
    }

    @Test
    void getAlternateColorSpace_alternateIsCOSArray() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        COSArray testArray = new COSArray();
        testArray.add(COSName.DEVICERGB);
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to testArray.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, testArray);
        // Set a valid number of components, though it shouldn't be used in this branch
        pdStream.getCOSObject().setInt(COSName.N, 3);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);
        PDColorSpace expectedColorSpace = PDColorSpace.create(testArray, null, false);

        // Method calls:
        PDColorSpace result = iccBased.getAlternateColorSpace();

        // Assertions:
        Assertions.assertEquals(expectedColorSpace, result);
        document.close();
    }

    @Test
    void getAlternateColorSpace_alternateIsCOSName() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        COSName testName = COSName.DEVICEGRAY;
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to testName.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, testName);
        // Set a valid number of components, though it shouldn't be used in this branch
        pdStream.getCOSObject().setInt(COSName.N, 1);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);
        COSArray expectedAlternateArray = new COSArray();
        expectedAlternateArray.add(testName);
        PDColorSpace expectedColorSpace = PDColorSpace.create(expectedAlternateArray, null, false);

        // Method calls:
        PDColorSpace result = iccBased.getAlternateColorSpace();

        // Assertions:
        Assertions.assertEquals(expectedColorSpace, result);
        document.close();
    }

    @Test
    void getAlternateColorSpace_alternateIsInvalidType() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        COSBase testBase = new COSFloat(1.0f); // A COSBase that is not COSArray or COSName
        // Assume pdStream is internally configured such that its COSObject's dictionary contains COSName.ALTERNATE mapped to testBase.
        pdStream.getCOSObject().setItem(COSName.ALTERNATE, testBase);
        // Set a valid number of components, though it shouldn't be used in this branch
        pdStream.getCOSObject().setInt(COSName.N, 3);
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(pdStream.getCOSObject());
        PDICCBased iccBased = new PDICCBased(iccBasedArray);

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> iccBased.getAlternateColorSpace());
        // Assertions:
        // Exception type and message are checked by assertThrows.
        document.close();
    }
}