package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;

public class PDField_getFullyQualifiedName_Test {

    @Test
    void getFullyQualifiedName_noParent_partialNameExists() throws Exception {
        // Setup
        COSDictionary fieldDict = new COSDictionary();
        fieldDict.setItem(COSName.N, COSName.COSName("FieldA"));
        PDField field = new FDFField(fieldDict);

        // Method calls
        String actualName = field.getFullyQualifiedName();

        // Assertions
        assertEquals("FieldA", actualName);
    }

    @Test
    void getFullyQualifiedName_noParent_partialNameIsNull() throws Exception {
        // Setup
        COSDictionary fieldDict = new COSDictionary();
        PDField field = new FDFField(fieldDict);

        // Method calls
        String actualName = field.getFullyQualifiedName();

        // Assertions
        assertEquals(null, actualName);
    }

    @Test
    void getFullyQualifiedName_withParent_partialNameExists() throws Exception {
        // Setup
        COSDictionary parentFieldDict = new COSDictionary();
        parentFieldDict.setItem(COSName.N, COSName.COSName("Parent"));
        FDFField parentField = new FDFField(parentFieldDict);
        COSDictionary childFieldDict = new COSDictionary();
        childFieldDict.setItem(COSName.N, COSName.COSName("Child"));
        PDField childField = new FDFField(childFieldDict, parentField);

        // Method calls
        String actualName = childField.getFullyQualifiedName();

        // Assertions
        assertEquals("Parent.Child", actualName);
    }

    @Test
    void getFullyQualifiedName_withParent_partialNameIsNull() throws Exception {
        // Setup
        COSDictionary parentFieldDict = new COSDictionary();
        parentFieldDict.setItem(COSName.N, COSName.COSName("Parent"));
        FDFField parentField = new FDFField(parentFieldDict);
        COSDictionary childFieldDict = new COSDictionary(); // Empty dictionary for null partial name
        PDField childField = new FDFField(childFieldDict, parentField);

        // Method calls
        String actualName = childField.getFullyQualifiedName();

        // Assertions
        assertEquals("Parent", actualName);
    }
}