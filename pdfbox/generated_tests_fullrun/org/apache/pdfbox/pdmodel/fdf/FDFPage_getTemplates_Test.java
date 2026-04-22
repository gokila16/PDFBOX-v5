package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.fdf.FDFTemplate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFPage_getTemplates_Test {

    @Test
    public void getTemplatesReturnsNullWhenNoTemplatesArray() throws Exception {
        // Scenario: Verifies that getTemplates() returns null when the underlying FDFPage (which extends COSDictionary)
        // does not contain a COSArray for COSName.TEMPLATES.
        // Covers branches: Branch 1 (array is null)
        // Setup:
        FDFPage instance = new FDFPage();
        // By default, getCOSArray(COSName.TEMPLATES) will return null if no item is set.
        
        // Method calls:
        List<FDFTemplate> result = instance.getTemplates();
        
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getTemplatesReturnsEmptyListWhenTemplatesArrayIsEmpty() throws Exception {
        // Scenario: Verifies that getTemplates() returns an empty COSArrayList when the underlying FDFPage
        // contains an empty COSArray for COSName.TEMPLATES.
        // Covers branches: Branch 1 (array is not null), Branch 2 (loop does not execute)
        // Setup:
        // The FDFPage class is a PD-level object that wraps an internal COSDictionary.
        // The setItem method is not directly available on FDFPage itself.
        // To set properties, we must create a COSDictionary, set items on it,
        // and then pass this dictionary to the FDFPage constructor.
        COSDictionary pageDict = new COSDictionary();
        COSArray emptyArray = new COSArray();
        pageDict.setItem(COSName.TEMPLATES, emptyArray); // Corrected: set item on the underlying dictionary
        FDFPage instance = new FDFPage(pageDict); // Corrected: instantiate FDFPage with the prepared dictionary
        
        // Method calls:
        List<FDFTemplate> result = instance.getTemplates();
        
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertEquals(0, result.size());
    }

    @Test
    public void getTemplatesReturnsListOfTemplatesWhenTemplatesArrayHasElements() throws Exception {
        // Scenario: Verifies that getTemplates() returns a COSArrayList containing FDFTemplate objects
        // when the underlying FDFPage contains a COSArray with COSDictionary elements for COSName.TEMPLATES.
        // Covers branches: Branch 1 (array is not null), Branch 2 (loop executes)
        // Setup:
        // The FDFPage class is a PD-level object that wraps an internal COSDictionary.
        // The setItem method is not directly available on FDFPage itself.
        // To set properties, we must create a COSDictionary, set items on it,
        // and then pass this dictionary to the FDFPage constructor.
        COSDictionary pageDict = new COSDictionary();
        COSDictionary templateDict1 = new COSDictionary();
        COSDictionary templateDict2 = new COSDictionary();
        COSArray templatesArray = new COSArray();
        templatesArray.add(templateDict1);
        templatesArray.add(templateDict2);
        pageDict.setItem(COSName.TEMPLATES, templatesArray); // Corrected: set item on the underlying dictionary
        FDFPage instance = new FDFPage(pageDict); // Corrected: instantiate FDFPage with the prepared dictionary
        
        // Method calls:
        List<FDFTemplate> result = instance.getTemplates();
        
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArrayList);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.get(0) instanceof FDFTemplate);
        Assertions.assertTrue(result.get(1) instanceof FDFTemplate);
    }
}