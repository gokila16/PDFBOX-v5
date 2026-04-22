package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_getOpenAction_Test {

    private PDDocumentCatalog root = new PDDocumentCatalog(new PDDocument());

    @Test
    public void getOpenActionReturnsPDActionWhenOpenActionIsCOSDictionary() throws IOException {
        COSDictionary mockDictionary = new COSDictionary();
        PDAction mockAction = PDActionFactory.createAction(mockDictionary);
        root.setItem(COSName.OPEN_ACTION, mockDictionary);
        PDDestinationOrAction result = root.getOpenAction();
        Assertions.assertEquals(mockAction, result);
    }

    @Test
    public void getOpenActionReturnsPDDestinationWhenOpenActionIsCOSArray() throws IOException {
        COSArray mockArray = new COSArray();
        PDDestination mockDestination = PDDestination.create(mockArray);
        root.setItem(COSName.OPEN_ACTION, mockArray);
        PDDestinationOrAction result = root.getOpenAction();
        Assertions.assertEquals(mockDestination, result);
    }

    @Test
    public void getOpenActionReturnsNullWhenOpenActionIsNeither() throws IOException {
        root.setItem(COSName.OPEN_ACTION, (COSBase) null);
        PDDestinationOrAction result = root.getOpenAction();
        Assertions.assertNull(result);
    }
}