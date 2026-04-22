package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionFactory_createAction_Test {

    @Test
    public void testCreateActionWithJavaScript() throws Exception {
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, PDActionJavaScript.SUB_TYPE);
        PDAction retval = PDActionFactory.createAction(action);
        Assertions.assertTrue(retval instanceof PDActionJavaScript);
    }

    @Test
    public void testCreateActionWithGoTo() throws Exception {
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, PDActionGoTo.SUB_TYPE);
        PDAction retval = PDActionFactory.createAction(action);
        Assertions.assertTrue(retval instanceof PDActionGoTo);
    }

    @Test
    public void testCreateActionWithNullInput() throws Exception {
        COSDictionary action = null; // Explicitly assign null to a variable
        Assertions.assertThrows(NullPointerException.class, () -> PDActionFactory.createAction(action));
    }
}