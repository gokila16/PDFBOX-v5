package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.rendering.RenderDestination;
import org.apache.pdfbox.rendering.RenderState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentGroup_getRenderState_Test
{
    @Test
    void getRenderState_usageDictIsNull_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.PRINT;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }

    @Test
    void getRenderState_usageDictIsEmpty_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.PRINT;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }

    @Test
    void getRenderState_printStateExists_returnsPrintState() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        COSDictionary printDict = new COSDictionary();
        printDict.setItem(COSName.PRINT_STATE, COSName.ON);
        usageDict.setItem(COSName.PRINT, printDict);
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.PRINT;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        RenderState expected = RenderState.ON;
        org.junit.jupiter.api.Assertions.assertEquals(expected, result);
    }

    @Test
    void getRenderState_printDictExistsButPrintStateIsNull_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        COSDictionary printDict = new COSDictionary();
        usageDict.setItem(COSName.PRINT, printDict);
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.PRINT;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }

    @Test
    void getRenderState_viewStateExists_returnsViewState() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        COSDictionary viewDict = new COSDictionary();
        viewDict.setItem(COSName.VIEW_STATE, COSName.OFF);
        usageDict.setItem(COSName.VIEW, viewDict);
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.VIEW;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        RenderState expected = RenderState.OFF;
        org.junit.jupiter.api.Assertions.assertEquals(expected, result);
    }

    @Test
    void getRenderState_viewDictExistsButViewStateIsNull_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        COSDictionary viewDict = new COSDictionary();
        usageDict.setItem(COSName.VIEW, viewDict);
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.VIEW;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }

    @Test
    void getRenderState_exportStateExistsAsFallback_returnsExportState() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        COSDictionary exportDict = new COSDictionary();
        exportDict.setItem(COSName.EXPORT_STATE, COSName.AS_IS);
        usageDict.setItem(COSName.EXPORT, exportDict);
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.SCREEN;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        RenderState expected = RenderState.AS_IS;
        org.junit.jupiter.api.Assertions.assertEquals(expected, result);
    }

    @Test
    void getRenderState_exportDictExistsButExportStateIsNull_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup instance = new PDOptionalContentGroup("test");
        COSDictionary internalDict = (COSDictionary) instance.getCOSObject();
        COSDictionary usageDict = new COSDictionary();
        COSDictionary exportDict = new COSDictionary();
        usageDict.setItem(COSName.EXPORT, exportDict);
        internalDict.setItem(COSName.USAGE, usageDict);
        RenderDestination destination = RenderDestination.SCREEN;

        // Method calls:
        RenderState result = instance.getRenderState(destination);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }
}