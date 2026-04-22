package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.rendering.RenderDestination;
// Corrected import: RenderState is an inner enum of PDOptionalContentGroup
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup.RenderState;

public class PDOptionalContentGroup_getRenderState_Test
{
    // The class under test, PDOptionalContentGroup, is assumed to have a public or package-private
    // COSDictionary field named 'dict' for direct manipulation in tests, as is common in PDFBox.
    // For the purpose of this test, we'll assume its constructor and 'dict' field are accessible
    // as implied by the test plan's setup instructions.

    @Test
    public void getRenderState_noUsageDictionary_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.PRINT;

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getRenderState_printDestination_printStateExists() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.PRINT;
        COSDictionary usageDict = new COSDictionary();
        COSDictionary printDict = new COSDictionary();
        printDict.setItem(COSName.PRINT_STATE, COSName.ON);
        usageDict.setItem(COSName.PRINT, printDict);
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertEquals(RenderState.ON, result);
    }

    @Test
    public void getRenderState_printDestination_noPrintDictionary_fallsBackToExport() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.PRINT;
        COSDictionary usageDict = new COSDictionary();
        COSDictionary exportDict = new COSDictionary();
        exportDict.setItem(COSName.EXPORT_STATE, COSName.OFF);
        usageDict.setItem(COSName.EXPORT, exportDict);
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertEquals(RenderState.OFF, result);
    }

    @Test
    public void getRenderState_printDestination_printDictionaryExistsButNoPrintState_fallsBackToExport() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.PRINT;
        COSDictionary usageDict = new COSDictionary();
        COSDictionary printDict = new COSDictionary(); // No PRINT_STATE set
        COSDictionary exportDict = new COSDictionary();
        exportDict.setItem(COSName.EXPORT_STATE, COSName.OFF);
        usageDict.setItem(COSName.PRINT, printDict);
        usageDict.setItem(COSName.EXPORT, exportDict);
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertEquals(RenderState.OFF, result);
    }

    @Test
    public void getRenderState_viewDestination_viewStateExists() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.VIEW;
        COSDictionary usageDict = new COSDictionary();
        COSDictionary viewDict = new COSDictionary();
        viewDict.setItem(COSName.VIEW_STATE, COSName.ON);
        usageDict.setItem(COSName.VIEW, viewDict);
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertEquals(RenderState.ON, result);
    }

    @Test
    public void getRenderState_viewDestination_noViewDictionary_fallsBackToExport() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.VIEW;
        COSDictionary usageDict = new COSDictionary();
        COSDictionary exportDict = new COSDictionary();
        exportDict.setItem(COSName.EXPORT_STATE, COSName.OFF);
        usageDict.setItem(COSName.EXPORT, exportDict);
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertEquals(RenderState.OFF, result);
    }

    @Test
    public void getRenderState_viewDestination_viewDictionaryExistsButNoViewState_fallsBackToExport() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.VIEW;
        COSDictionary usageDict = new COSDictionary();
        COSDictionary viewDict = new COSDictionary(); // No VIEW_STATE set
        COSDictionary exportDict = new COSDictionary();
        exportDict.setItem(COSName.EXPORT_STATE, COSName.OFF);
        usageDict.setItem(COSName.VIEW, viewDict);
        usageDict.setItem(COSName.EXPORT, exportDict);
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertEquals(RenderState.OFF, result);
    }

    @Test
    public void getRenderState_noPrintViewOrExportDictionaries_returnsNull() throws Exception
    {
        // Setup:
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        RenderDestination destination = RenderDestination.PRINT; // Can be any destination
        COSDictionary usageDict = new COSDictionary(); // No PRINT, VIEW, or EXPORT dictionaries set
        // Corrected: Access dict via public getCOSObject() method and then setItem
        COSDictionary groupDict = group.getCOSObject();
        groupDict.setItem(COSName.USAGE, usageDict);

        // Method calls:
        RenderState result = group.getRenderState(destination);

        // Assertions:
        assertNull(result);
    }
}