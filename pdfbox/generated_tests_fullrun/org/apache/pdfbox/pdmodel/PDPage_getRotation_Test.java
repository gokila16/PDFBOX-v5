package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDPage_getRotation_Test
{
    @Test
    void getRotation_noRotationAttribute() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(0, actualRotation);
    }

    @Test
    void getRotation_nonCOSNumberAttribute() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSDictionary nonNumberObject = new COSDictionary();
        dictionary.setItem(COSName.ROTATE, nonNumberObject);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(0, actualRotation);
    }

    @Test
    void getRotation_validPositiveMultipleOf90() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber rotationNumber = COSNumber.get("90");
        dictionary.setItem(COSName.ROTATE, rotationNumber);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(90, actualRotation);
    }

    @Test
    void getRotation_zeroRotation() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber rotationNumber = COSNumber.get("0");
        dictionary.setItem(COSName.ROTATE, rotationNumber);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(0, actualRotation);
    }

    @Test
    void getRotation_invalidNonMultipleOf90() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber rotationNumber = COSNumber.get("45");
        dictionary.setItem(COSName.ROTATE, rotationNumber);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(0, actualRotation);
    }

    @Test
    void getRotation_negativeMultipleOf90() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber rotationNumber = COSNumber.get("-90");
        dictionary.setItem(COSName.ROTATE, rotationNumber);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(270, actualRotation);
    }

    @Test
    void getRotation_largePositiveMultipleOf90() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber rotationNumber = COSNumber.get("450");
        dictionary.setItem(COSName.ROTATE, rotationNumber);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(90, actualRotation);
    }

    @Test
    void getRotation_largeNegativeMultipleOf90() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber rotationNumber = COSNumber.get("-450");
        dictionary.setItem(COSName.ROTATE, rotationNumber);
        PDPage page = new PDPage(dictionary);
        // Method calls:
        int actualRotation = page.getRotation();
        // Assertions:
        Assertions.assertEquals(270, actualRotation);
    }
}