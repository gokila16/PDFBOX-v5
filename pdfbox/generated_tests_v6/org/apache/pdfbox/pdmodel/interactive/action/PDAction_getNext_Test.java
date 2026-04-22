package org.apache.pdfbox.pdmodel.interactive.action;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAction_getNext_Test {

    @Test
    public void testGetNextSingleAction() throws Exception {
        COSDictionary actionDict = new COSDictionary();
        COSDictionary singleActionDict = new COSDictionary();
        actionDict.setItem(COSName.NEXT, singleActionDict);
        PDDestinationOrAction action = PDActionFactory.createAction(actionDict);
        List<PDAction> expectedList = new COSArrayList<>(List.of(PDActionFactory.createAction(singleActionDict)), singleActionDict, action, COSName.NEXT);
        List<PDAction> actualList = action.getNext();
        Assertions.assertEquals(expectedList, actualList);
    }

    @Test
    public void testGetNextMultipleActions() throws Exception {
        COSDictionary actionDict = new COSDictionary();
        COSArray actionArray = new COSArray();
        COSDictionary firstActionDict = new COSDictionary();
        COSDictionary secondActionDict = new COSDictionary();
        actionArray.add(firstActionDict);
        actionArray.add(secondActionDict);
        actionDict.setItem(COSName.NEXT, actionArray);
        List<PDAction> expectedList = new COSArrayList<>(List.of(PDActionFactory.createAction(firstActionDict), PDActionFactory.createAction(secondActionDict)), actionArray);
        PDDestinationOrAction action = PDActionFactory.createAction(actionDict);
        List<PDAction> actualList = action.getNext();
        Assertions.assertEquals(expectedList, actualList);
    }

    @Test
    public void testGetNextNullAction() throws Exception {
        COSDictionary actionDict = new COSDictionary();
        PDDestinationOrAction action = PDActionFactory.createAction(actionDict);
        Assertions.assertThrows(NullPointerException.class, () -> action.getNext());
    }
}