package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDButton;
// PDCheckBox is not directly used for instantiation anymore, but might be needed for other tests or context.
// For this specific test, we instantiate PDButton directly.
// import org.apache.pdfbox.pdmodel.interactive.form.PDCheckBox; 

// Class name corrected as per constraint 1
public class PDButton_setValue_1_Test
{
    @Test
    void setValueWithEmptyExportValuesThrowsIllegalArgumentException() throws Exception
    {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray opt = new COSArray();
        fieldDictionary.setItem(COSName.OPT, opt);

        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);

        // Root cause: The previous code tried to instantiate PDCheckBox with a constructor
        // (PDAcroForm, COSDictionary) which does not exist for PDCheckBox.
        // PDButton, however, does have such a constructor. Since the method under test
        // is from PDButton, instantiating PDButton directly is appropriate and resolves the compilation error.
        PDButton pdButton = new PDButton(acroForm, fieldDictionary);

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdButton.setValue(0));
        document.close(); // Clean up resources
    }

    @Test
    void setValueWithNoOptEntryThrowsIllegalArgumentException() throws Exception
    {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        // No COSName.OPT item set, so getExportValues() will be empty

        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);

        // Corrected line: Instantiate PDButton directly.
        PDButton pdButton = new PDButton(acroForm, fieldDictionary);

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdButton.setValue(0));
        document.close(); // Clean up resources
    }

    @Test
    void setValueWithNonArrayOptEntryThrowsIllegalArgumentException() throws Exception
    {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setItem(COSName.OPT, COSName.A); // COSName.A is not a COSArray

        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);

        // Corrected line: Instantiate PDButton directly.
        PDButton pdButton = new PDButton(acroForm, fieldDictionary);

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdButton.setValue(0));
        document.close(); // Clean up resources
    }

    @Test
    void setValueWithNegativeIndexThrowsIllegalArgumentException() throws Exception
    {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray opt = new COSArray();
        opt.add(new COSString("Value0"));
        opt.add(new COSString("Value1"));
        fieldDictionary.setItem(COSName.OPT, opt);

        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);

        // Corrected line: Instantiate PDButton directly.
        PDButton pdButton = new PDButton(acroForm, fieldDictionary);

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdButton.setValue(-1));
        document.close(); // Clean up resources
    }

    @Test
    void setValueWithIndexOutOfBoundsThrowsIllegalArgumentException() throws Exception
    {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray opt = new COSArray();
        opt.add(new COSString("Value0"));
        opt.add(new COSString("Value1")); // Size is 2, valid indices are 0, 1
        fieldDictionary.setItem(COSName.OPT, opt);

        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);

        // Corrected line: Instantiate PDButton directly.
        PDButton pdButton = new PDButton(acroForm, fieldDictionary);

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdButton.setValue(2)); // Index 2 is out of bounds
        document.close(); // Clean up resources
    }

    @Test
    void setValueWithValidIndexDoesNotThrowException() throws Exception
    {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray opt = new COSArray();
        opt.add(new COSString("Value0"));
        opt.add(new COSString("Value1"));
        fieldDictionary.setItem(COSName.OPT, opt);

        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);

        // Corrected line: Instantiate PDButton directly.
        PDButton pdButton = new PDButton(acroForm, fieldDictionary);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> pdButton.setValue(0));
        document.close(); // Clean up resources
    }
}