package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType1;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PDShadingType1_getDomain_Test {

    private PDShadingType1 pdShadingType1;
    private COSArray mockDomainArray;

    @BeforeEach
    public void setUp() {
        pdShadingType1 = mock(PDShadingType1.class);
        mockDomainArray = new COSArray();
        mockDomainArray.add(new COSFloat(0)); // Use COSFloat to create a number
        mockDomainArray.add(new COSFloat(1)); // Use COSFloat to create a number
        
        // Mocking the behavior of getCOSObject().getCOSArray(COSName.DOMAIN)
        when(pdShadingType1.getCOSObject().getCOSArray(COSName.DOMAIN)).thenReturn(mockDomainArray);
    }

    @Test
    public void testGetDomainReturnsCorrectValues() {
        // Act
        COSArray domainArray = pdShadingType1.getDomain();

        // Assert
        assertEquals(mockDomainArray, domainArray, "The domain array returned should match the expected mock domain array.");
    }

    @Test
    public void testGetDomainCachesValue() {
        // Act
        COSArray firstCallDomainArray = pdShadingType1.getDomain();
        COSArray secondCallDomainArray = pdShadingType1.getDomain();

        // Assert
        assertEquals(firstCallDomainArray, secondCallDomainArray, "Subsequent calls to getDomain should return the cached domain array.");
    }
}