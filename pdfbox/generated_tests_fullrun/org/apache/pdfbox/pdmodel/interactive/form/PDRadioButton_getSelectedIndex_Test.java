package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDRadioButton;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.cos.COSDictionary;

public class PDRadioButton_getSelectedIndex_Test {

    @Test
    void getSelectedIndexNoWidgets() throws Exception {
        // Setup:
        // PDRadioButton constructor and setWidgets are assumed to be implicitly allowed for test setup.
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        instance.setWidgets(widgets);
        // Method calls:
        int result = instance.getSelectedIndex();
        // Assertions:
        Assertions.assertEquals(-1, result);
    }

    @Test
    void getSelectedIndexFirstWidgetEffectivelySelected() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        List<PDAnnotationWidget> widgets = new ArrayList<>();

        // PDAnnotationWidget.setAppearanceState is a hallucinated method and cannot be used.
        // PDAnnotationWidget's constructor PDAnnotationWidget(COSDictionary dictionary) is used.
        // We assume new COSDictionary() is implicitly allowed for object creation.
        // For widgets created with an empty COSDictionary, widget.getAppearanceState() will return null.
        // The method under test checks '!COSName.Off.equals(widget.getAppearanceState())'.
        // Since COSName.Off.equals(null) is false, '!COSName.Off.equals(null)' evaluates to true.
        // Thus, any widget created this way will be considered "selected" by getSelectedIndex().
        PDAnnotationWidget widget1 = new PDAnnotationWidget(new COSDictionary());
        widgets.add(widget1);
        PDAnnotationWidget widget2 = new PDAnnotationWidget(new COSDictionary());
        widgets.add(widget2);
        instance.setWidgets(widgets);
        // Method calls:
        int result = instance.getSelectedIndex();
        // Assertions:
        // The first widget (widget1) will be considered selected because its appearance state is null (not COSName.Off).
        Assertions.assertEquals(0, result);
    }

    @Test
    void getSelectedIndexMultipleWidgetsFirstEffectivelySelected() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        // As explained above, all widgets created with an empty COSDictionary will be effectively "selected".
        PDAnnotationWidget widget1 = new PDAnnotationWidget(new COSDictionary());
        widgets.add(widget1);
        PDAnnotationWidget widget2 = new PDAnnotationWidget(new COSDictionary());
        widgets.add(widget2);
        PDAnnotationWidget widget3 = new PDAnnotationWidget(new COSDictionary());
        widgets.add(widget3);
        instance.setWidgets(widgets);
        // Method calls:
        int result = instance.getSelectedIndex();
        // Assertions:
        // The first widget (widget1) will be considered selected.
        Assertions.assertEquals(0, result);
    }
}