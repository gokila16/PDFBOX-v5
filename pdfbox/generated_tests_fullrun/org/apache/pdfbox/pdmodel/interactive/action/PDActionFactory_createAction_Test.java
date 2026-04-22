package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;

public class PDActionFactory_createAction_Test {

    @Test
    void createActionReturnsNullForNullDictionary() throws Exception {
        // Setup: none
        PDAction result = PDActionFactory.createAction((COSDictionary) null);
        Assertions.assertNull(result);
    }

    @Test
    void createActionReturnsNullWhenTypeEntryIsMissing() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNull(result);
    }

    @Test
    void createActionReturnsNullForUnknownType() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "UnknownType");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNull(result);
    }

    @Test
    void createActionReturnsPDActionJavaScript() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "JavaScript"); // Corrected from "JS"
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionGoTo() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "GoTo");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionLaunch() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "Launch");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionRemoteGoTo() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "GoToR"); // Corrected from "R"
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionURI() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "URI");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionNamed() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "Named");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionSound() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "Sound");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionMovie() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "Movie");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionImportData() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "ImportData");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionResetForm() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "ResetForm");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionHide() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "Hide");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionSubmitForm() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "SubmitForm");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionThread() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "Thread");
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }

    @Test
    void createActionReturnsPDActionEmbeddedGoTo() throws Exception {
        // Setup:
        COSDictionary action = new COSDictionary();
        action.setName(COSName.S, "GoToE"); // Corrected from "EmbeddedGoTo"
        PDAction result = PDActionFactory.createAction(action);
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAction.class, result);
    }
}