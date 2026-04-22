package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.lang.NullPointerException;
// The original import 'org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestinationNameTreeNode'
// is incorrect for PDFBOX-v5. In PDFBOX-v5, the 'setDests' method expects a 'PDNameTreeNode<PDDestination>'.
// Therefore, the import and the type used in the test must be updated.
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.PDNameTreeNode;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;

class PDDocumentNameDictionary_setDests_Test {

    @Test
    void setDestsThrowsNullPointerExceptionWhenCatalogIsNull() throws Exception {
        // Setup
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(null);
        // The type 'PDDestinationNameTreeNode' is not found in PDFBOX-v5.
        // It has been replaced by 'PDNameTreeNode<PDDestination>'.
        PDNameTreeNode<PDDestination> dests = new PDNameTreeNode<>();

        // Method calls & Assertions
        assertThrows(NullPointerException.class, () -> instance.setDests(dests));
    }
}