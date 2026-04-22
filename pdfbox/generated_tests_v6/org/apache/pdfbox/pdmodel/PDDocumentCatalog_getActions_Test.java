package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDDocumentCatalogAdditionalActions;
import org.apache.pdfbox.pdmodel.interactive.action.PDDocumentCatalog; // Added missing import
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDDocumentCatalog_getActions_Test {

    @Test
    void happyPathGetActions() throws Exception {
        COSDictionary root = new COSDictionary();
        PDDocumentCatalog catalog = new PDDocumentCatalog(root);
        PDDocumentCatalogAdditionalActions actions = catalog.getActions();
        assertNotNull(actions);
    }

    @Test
    void edgeCaseGetActionsWithExistingActions() throws Exception {
        COSDictionary root = new COSDictionary();
        COSDictionary existingActions = new COSDictionary();
        root.setItem(COSName.AA, existingActions);
        PDDocumentCatalog catalog = new PDDocumentCatalog(root);
        PDDocumentCatalogAdditionalActions actions = catalog.getActions();
        assertNotNull(actions);
    }

    @Test
    void nullRootGetActions() throws Exception {
        PDDocumentCatalog catalog = new PDDocumentCatalog((COSDictionary) null);
        assertThrows(NullPointerException.class, () -> catalog.getActions());
    }
}