package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;
import org.apache.pdfbox.pdmodel.PDDocument; // Added this import to allow instantiation of PDAcroForm

public class PDButton_getOnValues_Test {

    @Test
    public void getOnValues_exportValuesPresent() throws Exception {
        // Scenario: Verifies that if `getExportValues()` returns a non-empty list, the method returns a Set containing these values and returns early.
        // Covers branches: Branch 1 (taken)
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray exportOptions = new COSArray();
        exportOptions.add(new COSString("Yes"));
        exportOptions.add(new COSString("No"));
        fieldDictionary.setItem(COSName.OPT, exportOptions);

        // Fix: The PDButton constructor requires a PDAcroForm instance.
        // Create a dummy PDAcroForm, passing null for PDDocument as it's not used by getOnValues.
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);

        PDButton pdButton = new PDButton(fieldDictionary, acroForm) {}; // Corrected constructor call
        // Method calls:
        Set<String> result = pdButton.getOnValues();
        // Assertions:
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.contains("Yes"));
        Assertions.assertTrue(result.contains("No"));
    }

    @Test
    public void getOnValues_noExportValues_noWidgets() throws Exception {
        // Scenario: Verifies that if both `getExportValues()` and `getWidgets()` return empty lists, the method returns an empty Set.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken)
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        // No /Opt entry, no /Kids entry, or empty ones, to simulate empty exportValues and widgets

        // Fix: The PDButton constructor requires a PDAcroForm instance.
        // Create a dummy PDAcroForm, passing null for PDDocument as it's not used by getOnValues.
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);

        PDButton pdButton = new PDButton(fieldDictionary, acroForm) {}; // Corrected constructor call
        // Method calls:
        Set<String> result = pdButton.getOnValues();
        // Assertions:
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getOnValues_noExportValues_widgetsPresent() throws Exception {
        // Scenario: Verifies that if `getExportValues()` is empty but `getWidgets()` returns widgets with valid "on" values, the method returns a Set of these "on" values.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken)
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        fieldDictionary.setItem(COSName.KIDS, kidsArray);

        // Widget 1 setup with "OnValueA"
        COSDictionary widgetDictionary1 = new COSDictionary();
        COSDictionary apDict1 = new COSDictionary();
        COSDictionary normalApDict1 = new COSDictionary();
        normalApDict1.setItem(COSName.getPDFName("OnValueA"), new COSString("some_stream_or_form_xobject"));
        normalApDict1.setItem(COSName.Off, new COSString("some_other_stream_or_form_xobject"));
        apDict1.setItem(COSName.N, normalApDict1);
        widgetDictionary1.setItem(COSName.AP, apDict1);
        kidsArray.add(widgetDictionary1);

        // Widget 2 setup with "OnValueB"
        COSDictionary widgetDictionary2 = new COSDictionary();
        COSDictionary apDict2 = new COSDictionary();
        COSDictionary normalApDict2 = new COSDictionary();
        normalApDict2.setItem(COSName.getPDFName("OnValueB"), new COSString("another_stream_or_form_xobject"));
        normalApDict2.setItem(COSName.Off, new COSString("yet_another_stream_or_form_xobject"));
        apDict2.setItem(COSName.N, normalApDict2);
        widgetDictionary2.setItem(COSName.AP, apDict2);
        kidsArray.add(widgetDictionary2);

        // Fix: The PDButton constructor requires a PDAcroForm instance.
        // Create a dummy PDAcroForm, passing null for PDDocument as it's not used by getOnValues.
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);

        PDButton pdButton = new PDButton(fieldDictionary, acroForm) {}; // Corrected constructor call
        // Method calls:
        Set<String> result = pdButton.getOnValues();
        // Assertions:
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.contains("OnValueA"));
        Assertions.assertTrue(result.contains("OnValueB"));
    }

    @Test
    public void getOnValues_noExportValues_widgetsWithNullOnValue() throws Exception {
        // Scenario: Verifies that if `getExportValues()` is empty and `getWidgets()` returns widgets, but `getOnValueForWidget()` (implicitly) returns `null` for some widgets (e.g., only "Off" state defined), `null` is added to the returned Set.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken)
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        fieldDictionary.setItem(COSName.KIDS, kidsArray);

        // Widget 1: has an "On" value
        COSDictionary widgetDictionary1 = new COSDictionary();
        COSDictionary apDict1 = new COSDictionary();
        COSDictionary normalApDict1 = new COSDictionary();
        normalApDict1.setItem(COSName.getPDFName("OnValueA"), new COSString("some_stream"));
        normalApDict1.setItem(COSName.Off, new COSString("some_other_stream"));
        apDict1.setItem(COSName.N, normalApDict1);
        widgetDictionary1.setItem(COSName.AP, apDict1);
        kidsArray.add(widgetDictionary1);

        // Widget 2: only "Off" value, simulating getOnValueForWidget returning null
        COSDictionary widgetDictionary2 = new COSDictionary();
        COSDictionary apDict2 = new COSDictionary();
        COSDictionary normalApDict2 = new COSDictionary();
        normalApDict2.setItem(COSName.Off, new COSString("yet_another_stream"));
        apDict2.setItem(COSName.N, normalApDict2);
        widgetDictionary2.setItem(COSName.AP, apDict2);
        kidsArray.add(widgetDictionary2);

        // Fix: The PDButton constructor requires a PDAcroForm instance.
        // Create a dummy PDAcroForm, passing null for PDDocument as it's not used by getOnValues.
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);

        PDButton pdButton = new PDButton(fieldDictionary, acroForm) {}; // Corrected constructor call
        // Method calls:
        Set<String> result = pdButton.getOnValues();
        // Assertions:
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.contains("OnValueA"));
        Assertions.assertTrue(result.contains(null));
    }
}