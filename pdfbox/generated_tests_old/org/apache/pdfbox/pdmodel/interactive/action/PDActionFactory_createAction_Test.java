package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDActionFactory_createAction_Test {

    @Test
    public void testCreateJavaScriptAction() {
        COSDictionary actionDictionary = new COSDictionary();
        actionDictionary.setItem(COSName.S, COSName.getPDFName(PDActionJavaScript.SUB_TYPE));

        PDAction action = PDActionFactory.createAction(actionDictionary);

        assertTrue(action instanceof PDActionJavaScript, "Expected action to be of type PDActionJavaScript");
    }

    @Test
    public void testCreateGoToAction() {
        COSDictionary actionDictionary = new COSDictionary();
        actionDictionary.setItem(COSName.S, COSName.getPDFName(PDActionGoTo.SUB_TYPE));

        PDAction action = PDActionFactory.createAction(actionDictionary);

        assertTrue(action instanceof PDActionGoTo, "Expected action to be of type PDActionGoTo");
    }

    @Test
    public void testCreateURIAction() {
        COSDictionary actionDictionary = new COSDictionary();
        actionDictionary.setItem(COSName.S, COSName.getPDFName(PDActionURI.SUB_TYPE));

        PDAction action = PDActionFactory.createAction(actionDictionary);

        assertTrue(action instanceof PDActionURI, "Expected action to be of type PDActionURI");
    }

    @Test
    public void testCreateSubmitFormAction() {
        COSDictionary actionDictionary = new COSDictionary();
        actionDictionary.setItem(COSName.S, COSName.getPDFName(PDActionSubmitForm.SUB_TYPE));

        PDAction action = PDActionFactory.createAction(actionDictionary);

        assertTrue(action instanceof PDActionSubmitForm, "Expected action to be of type PDActionSubmitForm");
    }

    @Test
    public void testCreateActionWithNullDictionary() {
        PDAction action = PDActionFactory.createAction(null);
        assertTrue(action == null, "Expected action to be null when input dictionary is null");
    }

    @Test
    public void testCreateActionWithUnknownType() {
        COSDictionary actionDictionary = new COSDictionary();
        actionDictionary.setItem(COSName.S, COSName.getPDFName("UnknownType"));

        PDAction action = PDActionFactory.createAction(actionDictionary);
        assertTrue(action == null, "Expected action to be null for unknown action type");
    }
}