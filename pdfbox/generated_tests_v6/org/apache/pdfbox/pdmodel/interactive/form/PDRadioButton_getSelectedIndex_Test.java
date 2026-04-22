package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDRadioButton_getSelectedIndex_Test {

    @Test
    void testGetSelectedIndexReturnsFirstSelectedIndex() throws Exception {
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        PDAnnotationWidget widget1 = new PDAnnotationWidget();
        widget1.setHighlightingMode("O"); // Changed from "On" to "O"
        widgets.add(widget1);
        PDAnnotationWidget widget2 = new PDAnnotationWidget();
        widget2.setHighlightingMode("Off");
        widgets.add(widget2);
        instance.setWidgets(widgets); // Assuming a method to set widgets exists
        int result = instance.getSelectedIndex();
        Assertions.assertEquals(0, result);
    }

    @Test
    void testGetSelectedIndexReturnsMinusOneWhenNoSelected() throws Exception {
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        PDAnnotationWidget widget1 = new PDAnnotationWidget();
        widget1.setHighlightingMode("Off");
        widgets.add(widget1);
        PDAnnotationWidget widget2 = new PDAnnotationWidget();
        widget2.setHighlightingMode("Off");
        widgets.add(widget2);
        instance.setWidgets(widgets); // Assuming a method to set widgets exists
        int result = instance.getSelectedIndex();
        Assertions.assertEquals(-1, result);
    }

    @Test
    void testGetSelectedIndexHandlesMultipleSameValueOptions() throws Exception {
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        PDAnnotationWidget widget1 = new PDAnnotationWidget();
        widget1.setHighlightingMode("O"); // Changed from "On" to "O"
        widgets.add(widget1);
        PDAnnotationWidget widget2 = new PDAnnotationWidget();
        widget2.setHighlightingMode("O"); // Changed from "On" to "O"
        widgets.add(widget2);
        instance.setWidgets(widgets); // Assuming a method to set widgets exists
        int result = instance.getSelectedIndex();
        Assertions.assertEquals(0, result);
    }
}