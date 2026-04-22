package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDChoice;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;

public class PDChoice_setValue_0_Test { // Class name changed as per constraint 1

    @Test
    @DisplayName("setValueSuccessfullyUpdatesCOSObjectAndRemovesIKey")
    void setValueSuccessfullyUpdatesCOSObjectAndRemovesIKey() throws IOException, URISyntaxException {
        // Setup
        File pdfFile = new File(getClass().getClassLoader().getResource("PDListBox.pdf").toURI());
        // Fix for: cannot find symbol method load(java.lang.String)
        // PDDocument.load typically takes a File object, not a String path.
        PDDocument document = PDDocument.load(pdfFile);
        // Fix for: cannot find symbol method getForm()
        // Assuming 'getAcroForm()' is the correct method name on PDDocument to retrieve the AcroForm.
        PDAcroForm acroForm = document.getAcroForm();
        PDField field = acroForm.getField("ChoiceField"); // Assuming "ChoiceField" is a PDListBox in PDListBox.pdf
        PDChoice pdChoice = (PDChoice) field;
        String expectedValue = "NewOption";

        // Method calls
        pdChoice.setValue(expectedValue);

        // Assertions
        COSDictionary cosObject = pdChoice.getCOSObject();
        String actualValue = cosObject.getString(COSName.V);
        Assertions.assertEquals(expectedValue, actualValue);
        // The plan specified `cosObject.getCOSObject(COSName.I)`, which is not a valid method on COSDictionary.
        // `getItem(COSName.I)` is the correct method to retrieve a COSBase item.
        // Also, `COSBase` is not in the planned imports, so `Object` is used for type compatibility.
        Object iKeyObject = cosObject.getItem(COSName.I);
        Assertions.assertNull(iKeyObject); // Verify that setSelectedOptionsIndex(null) removed the 'I' key
        document.close();
    }

    @Test
    @DisplayName("setValueThrowsIOExceptionWhenDocumentIsClosed")
    void setValueThrowsIOExceptionWhenDocumentIsClosed() throws IOException, URISyntaxException {
        // Setup
        File pdfFile = new File(getClass().getClassLoader().getResource("PDListBox.pdf").toURI());
        // Fix for: cannot find symbol method load(java.lang.String)
        PDDocument document = PDDocument.load(pdfFile);
        // Fix for: cannot find symbol method getForm()
        // Assuming 'getAcroForm()' is the correct method name on PDDocument to retrieve the AcroForm.
        PDAcroForm acroForm = document.getAcroForm();
        PDField field = acroForm.getField("ChoiceField"); // Assuming "ChoiceField" is a PDListBox in PDListBox.pdf
        PDChoice pdChoice = (PDChoice) field;
        document.close(); // Close the document before calling setValue
        String valueToSet = "InvalidValue";

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> pdChoice.setValue(valueToSet));
        // The assertThrows call itself verifies the expected exception.
    }
}