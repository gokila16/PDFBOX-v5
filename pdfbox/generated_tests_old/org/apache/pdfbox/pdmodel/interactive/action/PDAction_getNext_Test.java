package org.apache.pdfbox.pdmodel.interactive.action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class PDAction_getNext_Test {

    private PDAction action;

    @BeforeEach
    void setUp() {
        // Initialize the PDAction object with a concrete implementation
        action = new PDActionGoTo(); // Use a concrete subclass of PDAction
    }

    @Test
    void testGetNextSingleAction() {
        // Create a mock COSDictionary representing a single action
        COSDictionary singleActionDict = new COSDictionary();
        singleActionDict.setItem(COSName.TYPE, COSName.getPDFName("SomeActionType"));

        // Set the NEXT entry in the action dictionary to the single action dictionary
        action.getCOSObject().setItem(COSName.NEXT, singleActionDict);

        // Call the method under test
        List<PDAction> nextActions = action.getNext();

        // Verify the result
        assertNotNull(nextActions, "Expected a non-null list of actions");
        assertEquals(1, nextActions.size(), "Expected exactly one action in the list");
        assertEquals("SomeActionType", nextActions.get(0).getCOSObject().getItem(COSName.TYPE).toString(), "Expected action type to match");
    }

    @Test
    void testGetNextMultipleActions() {
        // Create a mock COSArray representing multiple actions
        COSArray actionsArray = new COSArray();
        COSDictionary firstActionDict = new COSDictionary();
        firstActionDict.setItem(COSName.TYPE, COSName.getPDFName("FirstActionType"));
        actionsArray.add(firstActionDict);

        COSDictionary secondActionDict = new COSDictionary();
        secondActionDict.setItem(COSName.TYPE, COSName.getPDFName("SecondActionType"));
        actionsArray.add(secondActionDict);

        // Set the NEXT entry in the action dictionary to the array of actions
        action.getCOSObject().setItem(COSName.NEXT, actionsArray);

        // Call the method under test
        List<PDAction> nextActions = action.getNext();

        // Verify the result
        assertNotNull(nextActions, "Expected a non-null list of actions");
        assertEquals(2, nextActions.size(), "Expected exactly two actions in the list");
        assertEquals("FirstActionType", nextActions.get(0).getCOSObject().getItem(COSName.TYPE).toString(), "Expected first action type to match");
        assertEquals("SecondActionType", nextActions.get(1).getCOSObject().getItem(COSName.TYPE).toString(), "Expected second action type to match");
    }
}