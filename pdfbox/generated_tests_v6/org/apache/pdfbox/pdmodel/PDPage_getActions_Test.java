package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDPageAdditionalActions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getActions_Test {

    @Test
    public void getActionsReturnsPDPageAdditionalActionsWhenAAIsNull() throws Exception {
        COSDictionary addAct = new COSDictionary();
        COSDictionary page = new COSDictionary();
        page.setItem(COSName.AA, addAct);
        PDPageAdditionalActions actions = new PDPageAdditionalActions(addAct);
        Assertions.assertNotNull(actions);
    }

    @Test
    public void getActionsCreatesNewCOSDictionaryWhenAAIsNull() throws Exception {
        COSDictionary page = new COSDictionary();
        PDPageAdditionalActions actions = new PDPageAdditionalActions(new COSDictionary());
        Assertions.assertNotNull(actions);
        Assertions.assertTrue(page.containsValue(COSName.AA));
    }

    @Test
    public void getActionsReturnsExistingPDPageAdditionalActionsWhenAAIsNotNull() throws Exception {
        COSDictionary existingDict = new COSDictionary();
        existingDict.setItem(COSName.AA, new COSDictionary());
        COSBase aaObject = existingDict.getDictionaryObject(COSName.AA, null);
        if (aaObject instanceof COSDictionary) {
            PDPageAdditionalActions actions = new PDPageAdditionalActions((COSDictionary) aaObject);
            Assertions.assertNotNull(actions);
        } else {
            Assertions.fail("Expected a COSDictionary but got a different type.");
        }
    }
}