package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.action.PDPageAdditionalActions;

public class PDPage_getActions_Test {

    @Test
    public void getActions_noExistingActions_createsNewActions() throws Exception {
        // Setup:
        PDPage page = new PDPage();

        // Method calls:
        PDPageAdditionalActions result = page.getActions();

        // Assertions:
        Assertions.assertNotNull(result);
        COSDictionary retrievedDictionary = (COSDictionary) page.getCOSObject().getDictionaryObject(COSName.AA);
        Assertions.assertNotNull(retrievedDictionary);
        Assertions.assertSame(result.getCOSObject(), retrievedDictionary);
    }

    @Test
    public void getActions_existingActions_returnsExistingActions() throws Exception {
        // Setup:
        PDPage page = new PDPage();
        COSDictionary existingActionsDict = new COSDictionary();
        page.getCOSObject().setItem(COSName.AA, existingActionsDict);

        // Method calls:
        PDPageAdditionalActions result = page.getActions();

        // Assertions:
        Assertions.assertNotNull(result);
        COSDictionary retrievedDictionary = (COSDictionary) page.getCOSObject().getDictionaryObject(COSName.AA);
        Assertions.assertNotNull(retrievedDictionary);
        Assertions.assertSame(existingActionsDict, retrievedDictionary);
        Assertions.assertSame(result.getCOSObject(), existingActionsDict);
    }
}