package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDButton;
import org.apache.pdfbox.pdmodel.interactive.form.PDPushButton;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm; // Added import for PDAcroForm
import java.util.Collections; // Added import for Collections
import java.util.List; // Added import for List

class PDButton_setValue_0_Test { // Renamed class as per constraint

    @Test
    void setValueThrowsIllegalArgumentExceptionForInvalidValue() throws Exception {
        // Setup
        COSDictionary widgetDictionary = new COSDictionary(); // Dictionary for the widget
        PDDocument document = new PDDocument(); // Create a document
        PDAcroForm acroForm = new PDAcroForm(document); // Create an AcroForm
        // PDButton is abstract; instantiate a concrete subclass like PDPushButton
        PDButton button = new PDPushButton(acroForm); // Corrected: Pass PDAcroForm to constructor
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDictionary); // Create the widget
        button.setWidgets(Collections.singletonList(widget)); // Associate widget with button

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> button.setValue("InvalidOption"));
    }

    @Test
    void setValueWithEmptyExportValuesUpdatesByValue() throws IOException {
        // Setup
        COSDictionary widgetDictionary = new COSDictionary(); // Dictionary for the widget
        PDDocument document = new PDDocument(); // Create a document
        PDAcroForm acroForm = new PDAcroForm(document); // Create an AcroForm
        // PDButton is abstract; instantiate a concrete subclass like PDPushButton
        PDButton button = new PDPushButton(acroForm); // Corrected: Pass PDAcroForm to constructor
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDictionary); // Create the widget
        button.setWidgets(Collections.singletonList(widget)); // Associate widget with button
        String valueToSet = "Yes"; // Assuming "Yes" is a valid option

        // Method calls & Assertions
        Assertions.assertDoesNotThrow(() -> button.setValue(valueToSet));
        Assertions.assertEquals(valueToSet, button.getValue());
    }

    @Test
    void setValueWithNonEmptyExportValuesUpdatesByOption() throws IOException {
        // Setup
        COSDictionary widgetDictionary = new COSDictionary(); // Dictionary for the widget
        PDDocument document = new PDDocument(); // Create a document
        PDAcroForm acroForm = new PDAcroForm(document); // Create an AcroForm
        // PDButton is abstract; instantiate a concrete subclass like PDPushButton
        PDButton button = new PDPushButton(acroForm); // Corrected: Pass PDAcroForm to constructor

        // Set Opt array on the button's field dictionary
        COSArray optArray = new COSArray();
        optArray.add(new COSString("Yes"));
        optArray.add(new COSString("Off"));
        button.getCOSObject().setItem(COSName.OPT, optArray); // Set Opt on the field's dictionary

        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDictionary); // Create the widget
        button.setWidgets(Collections.singletonList(widget)); // Associate widget with button
        String valueToSet = "Yes"; // "Yes" is a valid option from the Opt array

        // Method calls & Assertions
        Assertions.assertDoesNotThrow(() -> button.setValue(valueToSet));
        Assertions.assertEquals(valueToSet, button.getValue());
    }
}