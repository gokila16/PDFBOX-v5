package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createWidgetDictionary_Test {

    @Test
    void shouldThrowIndexOutOfBoundsExceptionWhenWidgetsListIsEmpty() throws Exception {
        // Fix: Cast null to PDAcroForm to resolve potential ambiguity with overloaded constructors
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources holderFormResources = new PDResources();
        List<PDAnnotationWidget> emptyWidgets = new ArrayList<>();
        signatureField.setWidgets(emptyWidgets);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.createWidgetDictionary(signatureField, holderFormResources));
    }

    @Test
    void shouldSetWidgetDictionaryPropertiesWhenValidInputs() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Fix: Cast null to PDAcroForm to resolve potential ambiguity with overloaded constructors
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        PDResources holderFormResources = new PDResources();
        PDAnnotationWidget widget = new PDAnnotationWidget();
        COSDictionary widgetCOSObject = new COSDictionary();
        widget.setCOSObject(widgetCOSObject);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        signatureField.setWidgets(widgets);
        Assertions.assertDoesNotThrow(() -> instance.createWidgetDictionary(signatureField, holderFormResources));
        COSBase retrievedDR = widgetCOSObject.getCOSObject(COSName.DR);
        Assertions.assertNotNull(retrievedDR);
        Assertions.assertTrue(retrievedDR instanceof COSDictionary);
    }
}