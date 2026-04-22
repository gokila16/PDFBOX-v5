package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;

public class PDTerminalField_importFDF_Test {

    // Helper class for PDAnnotationWidget to control its behavior for testing
    static class TestPDAnnotationWidget extends PDAnnotationWidget {
        private int currentFlags;

        public TestPDAnnotationWidget() {
            super(new COSDictionary()); // Must call super with a dictionary
        }

        @Override
        public int getAnnotationFlags() {
            return currentFlags;
        }

        @Override
        public void setAnnotationFlags(int flags) {
            this.currentFlags = flags;
        }

        public void setInitialAnnotationFlags(int flags) {
            this.currentFlags = flags;
        }
    }

    // Helper class for FDFField to control its behavior for testing
    static class TestFDFField extends FDFField {
        private Integer testWidgetFieldFlags;
        private Integer testSetWidgetFieldFlags;
        private Integer testClearWidgetFieldFlags;

        public TestFDFField() {
            super(new COSDictionary()); // Must call super with a dictionary
        }

        @Override
        public Integer getWidgetFieldFlags() {
            return testWidgetFieldFlags;
        }

        public void setTestWidgetFieldFlags(Integer flags) {
            this.testWidgetFieldFlags = flags;
        }

        @Override
        public Integer getSetWidgetFieldFlags() {
            return testSetWidgetFieldFlags;
        }

        public void setTestSetWidgetFieldFlags(Integer flags) {
            this.testSetWidgetFieldFlags = flags;
        }

        @Override
        public Integer getClearWidgetFieldFlags() {
            return testClearWidgetFieldFlags;
        }

        public void setTestClearWidgetFieldFlags(Integer flags) {
            this.testClearWidgetFieldFlags = flags;
        }
    }

    // Helper class for PDTerminalField to control its widget list for testing
    static class TestPDTerminalField extends PDTextField {
        private List<PDAnnotationWidget> testWidgets;

        public TestPDTerminalField(PDAcroForm acroForm) {
            super(acroForm);
            this.testWidgets = new ArrayList<>();
        }

        @Override
        public List<PDAnnotationWidget> getWidgets() {
            return testWidgets;
        }

        // This method is to inject the specific TestPDAnnotationWidget instances for the test.
        // It also ensures the underlying COSObject of the field is correctly set up
        // to reflect the widgets, mimicking PDField.setWidgets behavior.
        public void setTestWidgetsForTest(List<PDAnnotationWidget> widgets) {
            this.testWidgets = widgets;
            if (widgets != null && !widgets.isEmpty()) {
                if (widgets.size() == 1) {
                    // If there is only one widget, its dictionary is the dictionary of the field
                    // and it is not an array of kids.
                    COSDictionary widgetCOSObject = (COSDictionary) widgets.get(0).getCOSObject();
                    setCOSObject(widgetCOSObject);
                } else {
                    COSArray kidsArray = new COSArray();
                    for (PDAnnotationWidget widget : widgets) {
                        kidsArray.add(widget.getCOSObject());
                    }
                    getCOSObject().setItem(COSName.KIDS, kidsArray);
                }
            } else {
                getCOSObject().removeItem(COSName.KIDS);
            }
        }
    }

    @Test
    void importFDF_noWidgets_doesNothing() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        TestPDTerminalField instance = new TestPDTerminalField(_form_instance);
        FDFField fdfField = new TestFDFField();
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        instance.setTestWidgetsForTest(widgets);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        // No exceptions thrown.
        _doc_instance.close(); // Clean up resource
    }

    @Test
    void importFDF_widgetFieldFlagsNotNull_setsFlags() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        TestPDTerminalField instance = new TestPDTerminalField(_form_instance);
        TestFDFField fdfField = new TestFDFField();
        Integer expectedFlags = 123;
        fdfField.setTestWidgetFieldFlags(expectedFlags);
        TestPDAnnotationWidget widget = new TestPDAnnotationWidget();
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setTestWidgetsForTest(widgets);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(expectedFlags.intValue(), widget.getAnnotationFlags());
        _doc_instance.close(); // Clean up resource
    }

    @Test
    void importFDF_widgetFieldFlagsNull_setWidgetFieldFlagsNotNull_setsFlags() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        TestPDTerminalField instance = new TestPDTerminalField(_form_instance);
        TestFDFField fdfField = new TestFDFField();
        fdfField.setTestWidgetFieldFlags(null);
        Integer setFlags = 0b0010;
        fdfField.setTestSetWidgetFieldFlags(setFlags);
        TestPDAnnotationWidget widget = new TestPDAnnotationWidget();
        int initialFlags = 0b1001;
        widget.setInitialAnnotationFlags(initialFlags);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setTestWidgetsForTest(widgets);
        int expectedFlags = initialFlags | setFlags;

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(expectedFlags, widget.getAnnotationFlags());
        _doc_instance.close(); // Clean up resource
    }

    @Test
    void importFDF_widgetFieldFlagsNull_clearWidgetFieldFlagsNotNull_clearsFlags() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        TestPDTerminalField instance = new TestPDTerminalField(_form_instance);
        TestFDFField fdfField = new TestFDFField();
        fdfField.setTestWidgetFieldFlags(null);
        fdfField.setTestSetWidgetFieldFlags(null);
        Integer clearFlags = 0b0100;
        fdfField.setTestClearWidgetFieldFlags(clearFlags);
        TestPDAnnotationWidget widget = new TestPDAnnotationWidget();
        int initialFlags = 0b1110;
        widget.setInitialAnnotationFlags(initialFlags);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setTestWidgetsForTest(widgets);
        int expectedFlags = initialFlags & (~clearFlags);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(expectedFlags, widget.getAnnotationFlags());
        _doc_instance.close(); // Clean up resource
    }

    @Test
    void importFDF_widgetFieldFlagsNull_setAndClearWidgetFieldFlagsNotNull_appliesBoth() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        TestPDTerminalField instance = new TestPDTerminalField(_form_instance);
        TestFDFField fdfField = new TestFDFField();
        fdfField.setTestWidgetFieldFlags(null);
        Integer setFlags = 0b0010;
        fdfField.setTestSetWidgetFieldFlags(setFlags);
        Integer clearFlags = 0b0100;
        fdfField.setTestClearWidgetFieldFlags(clearFlags);
        TestPDAnnotationWidget widget = new TestPDAnnotationWidget();
        int initialFlags = 0b1001;
        widget.setInitialAnnotationFlags(initialFlags);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setTestWidgetsForTest(widgets);
        int intermediateFlags = initialFlags | setFlags;
        int expectedFlags = intermediateFlags & (~clearFlags);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(expectedFlags, widget.getAnnotationFlags());
        _doc_instance.close(); // Clean up resource
    }

    @Test
    void importFDF_widgetFieldFlagsNull_allOtherFlagsNull_noChange() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        TestPDTerminalField instance = new TestPDTerminalField(_form_instance);
        TestFDFField fdfField = new TestFDFField();
        fdfField.setTestWidgetFieldFlags(null);
        fdfField.setTestSetWidgetFieldFlags(null);
        fdfField.setTestClearWidgetFieldFlags(null);
        TestPDAnnotationWidget widget = new TestPDAnnotationWidget();
        int initialFlags = 0b1010;
        widget.setInitialAnnotationFlags(initialFlags);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setTestWidgetsForTest(widgets);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(initialFlags, widget.getAnnotationFlags());
        _doc_instance.close(); // Clean up resource
    }
}