package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PDVisibleSigBuilder_injectProcSetArray_Test {

    private PDFormXObject innerForm;
    private PDPage page;
    private PDResources innerFormResources;
    private PDResources imageFormResources;
    private PDResources holderFormResources;
    private COSArray procSet;

    @BeforeEach
    void setUp() {
        innerForm = mock(PDFormXObject.class);
        page = mock(PDPage.class);
        innerFormResources = mock(PDResources.class);
        imageFormResources = mock(PDResources.class);
        holderFormResources = mock(PDResources.class);
        procSet = new COSArray();

        // Mocking the getResources method to return the mocked resources
        when(innerForm.getResources()).thenReturn(innerFormResources);
        
        // Mocking the getCOSObject method to return a COSDictionary
        COSDictionary innerFormCOSObject = mock(COSDictionary.class);
        COSDictionary imageFormCOSObject = mock(COSDictionary.class);
        COSDictionary holderFormCOSObject = mock(COSDictionary.class);
        
        when(innerFormResources.getCOSObject()).thenReturn(innerFormCOSObject);
        when(imageFormResources.getCOSObject()).thenReturn(imageFormCOSObject);
        when(holderFormResources.getCOSObject()).thenReturn(holderFormCOSObject);
    }

    @Test
    void testInjectProcSetArray() {
        // Arrange
        PDVisibleSigBuilder visibleSigBuilder = new PDVisibleSigBuilder();
        
        // Act
        visibleSigBuilder.injectProcSetArray(innerForm, page, innerFormResources, imageFormResources, holderFormResources, procSet);

        // Assert
        verify(innerFormResources.getCOSObject()).setItem(COSName.PROC_SET, procSet);
        verify(page.getCOSObject()).setItem(COSName.PROC_SET, procSet);
        verify(innerFormResources.getCOSObject()).setItem(COSName.PROC_SET, procSet);
        verify(imageFormResources.getCOSObject()).setItem(COSName.PROC_SET, procSet);
        verify(holderFormResources.getCOSObject()).setItem(COSName.PROC_SET, procSet);
    }
}