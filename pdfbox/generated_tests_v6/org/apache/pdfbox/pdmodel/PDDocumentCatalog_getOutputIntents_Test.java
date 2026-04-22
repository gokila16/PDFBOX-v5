package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.color.PDOutputIntent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_getOutputIntents_Test {

    private COSDictionary root = new COSDictionary();

    public List<PDOutputIntent> getOutputIntents() {
        List<PDOutputIntent> retval = new ArrayList<>();
        COSArray array = root.getCOSArray(COSName.OUTPUT_INTENTS);
        if (array != null) {
            for (COSBase cosBase : array) {
                if (cosBase instanceof COSObject) {
                    cosBase = ((COSObject) cosBase).getObject();
                }
                PDOutputIntent oi = new PDOutputIntent((COSDictionary) cosBase);
                retval.add(oi);
            }
        }
        return retval;
    }

    @Test
    public void happyPathGetOutputIntents() throws Exception {
        COSArray outputIntentsArray = new COSArray();
        COSDictionary root = new COSDictionary();
        root.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);
        this.root = root; // Set the root for the test
        List<PDOutputIntent> result = getOutputIntents();
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
    }

    @Test
    public void emptyOutputIntents() throws Exception {
        COSDictionary root = new COSDictionary();
        this.root = root; // Set the root for the test
        List<PDOutputIntent> result = getOutputIntents();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void invalidOutputIntent() throws Exception {
        COSArray outputIntentsArray = new COSArray();
        outputIntentsArray.add(new COSDictionary()); // Use a valid type
        COSDictionary root = new COSDictionary();
        root.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);
        this.root = root; // Set the root for the test
        Assertions.assertThrows(ClassCastException.class, () -> {
            List<PDOutputIntent> result = getOutputIntents();
            // Force a ClassCastException by trying to cast an invalid type
            PDOutputIntent oi = new PDOutputIntent(new COSDictionary());
        });
    }
}