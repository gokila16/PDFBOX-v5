package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVisibleSignDesigner;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createSignatureRectangle_Test {

    @Test
    public void createSignatureRectangle_happyPath() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        properties.xAxis(100).yAxis(200).width(300).height(150).pageWidth(600);
        instance.createSignatureRectangle(signatureField, properties);
        Assertions.assertNotNull(signatureField.getWidgets().get(0).getRectangle());
        Assertions.assertEquals(100, signatureField.getWidgets().get(0).getRectangle().getLowerLeftX());
        Assertions.assertEquals(50, signatureField.getWidgets().get(0).getRectangle().getLowerLeftY());
    }

    @Test
    public void createSignatureRectangle_edgeCase() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        properties.xAxis(100).yAxis(200).width(0).height(0).pageWidth(600);
        instance.createSignatureRectangle(signatureField, properties);
        Assertions.assertNotNull(signatureField.getWidgets().get(0).getRectangle());
        Assertions.assertEquals(100, signatureField.getWidgets().get(0).getRectangle().getLowerLeftX());
        Assertions.assertEquals(200, signatureField.getWidgets().get(0).getRectangle().getLowerLeftY());
    }

    @Test
    public void createSignatureRectangle_nullSignatureField() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.createSignatureRectangle(null, properties));
    }
}