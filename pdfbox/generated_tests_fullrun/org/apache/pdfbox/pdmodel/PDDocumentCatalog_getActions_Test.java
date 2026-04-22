package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.interactive.action.PDDocumentCatalogAdditionalActions;

public class PDDocumentCatalog_getActions_Test {

    @Test
    public void getActions_noExistingActions_createsNewActions() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        COSDictionary catalogRootDict = catalog.getCOSObject();
        // A newly created PDDocumentCatalog's root dictionary should not contain COSName.AA by default.

        // Method calls:
        PDDocumentCatalogAdditionalActions result = catalog.getActions();

        // Assertions:
        Assertions.assertNotNull(result);
        // The PDDocumentCatalogAdditionalActions class does not have a public getCOSDictionary() method.
        // It is a common pattern in PDFBox for PD* classes to implement COSObjectable and provide getCOSObject().
        COSDictionary returnedDict = (COSDictionary) result.getCOSObject(); 
        Assertions.assertNotNull(returnedDict);
        COSDictionary actualAARoot = (COSDictionary) catalogRootDict.getDictionaryObject(COSName.AA);
        Assertions.assertSame(returnedDict, actualAARoot);
    }

    @Test
    public void getActions_withExistingActions_returnsExistingActions() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = document.getDocumentCatalog();
        COSDictionary catalogRootDict = catalog.getCOSObject();
        COSDictionary existingActionsDict = new COSDictionary();
        catalogRootDict.setItem(COSName.AA, existingActionsDict);

        // Method calls:
        PDDocumentCatalogAdditionalActions result = catalog.getActions();

        // Assertions:
        Assertions.assertNotNull(result);
        // The PDDocumentCatalogAdditionalActions class does not have a public getCOSDictionary() method.
        // It is a common pattern in PDFBox for PD* classes to implement COSObjectable and provide getCOSObject().
        COSDictionary returnedDict = (COSDictionary) result.getCOSObject(); 
        Assertions.assertNotNull(returnedDict);
        Assertions.assertSame(existingActionsDict, returnedDict);
        COSDictionary actualAARoot = (COSDictionary) catalogRootDict.getDictionaryObject(COSName.AA);
        Assertions.assertSame(existingActionsDict, actualAARoot);
    }
}