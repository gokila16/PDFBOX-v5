package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTerminalField_setWidgets_Test {

    @Test
    public void happyPathSetWidgets() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        List<PDAnnotationWidget> children = new ArrayList<>();
        PDAnnotationWidget widget1 = new PDAnnotationWidget();
        PDAnnotationWidget widget2 = new PDAnnotationWidget();
        children.add(widget1);
        children.add(widget2);
        
        instance.setWidgets(children);
        
        Assertions.assertEquals(2, ((COSArray) instance.getCOSObject().getItem(COSName.KIDS)).size());
        widget1.setParent(instance);
        widget2.setParent(instance);
    }

    @Test
    public void edgeCaseEmptyList() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        List<PDAnnotationWidget> children = new ArrayList<>();
        
        instance.setWidgets(children);
        
        Assertions.assertEquals(0, ((COSArray) instance.getCOSObject().getItem(COSName.KIDS)).size());
    }

    @Test
    public void expectedExceptionNullInput() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        List<PDAnnotationWidget> children = (List<PDAnnotationWidget>) null; // TODO: null input
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setWidgets(children));
    }
}