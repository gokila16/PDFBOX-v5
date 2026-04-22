package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;

public class PDVisibleSigBuilder_insertInnerFormToHolderResources_Test {

    @Test
    void insertsInnerFormIntoHolderResources() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument document = new PDDocument();
        PDStream stream = new PDStream(document);
        PDFormXObject innerForm = new PDFormXObject(stream);
        PDResources holderFormResources = new PDResources();
        COSName frmName = COSName.FRM;

        // Method calls:
        instance.insertInnerFormToHolderResources(innerForm, holderFormResources);
        PDXObject retrievedXObject = holderFormResources.getXObject(frmName);

        // Assertions:
        Assertions.assertNotNull(retrievedXObject, "The inner form should be retrievable from holder resources.");
        // The PDResources.getXObject method typically creates a new PDXObject instance
        // from the underlying COS object, even if the original object was also a PDXObject.
        // Therefore, assertSame (which checks for object identity) will fail.
        // We should use assertEquals to check for logical equality (i.e., if they represent the same content).
        Assertions.assertEquals(innerForm, retrievedXObject, "The retrieved object should be equal to the inserted inner form.");
        
        // Clean up the document created for the test
        document.close();
    }
}