package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PDShadingType2_getDomain_Test {

    private PDShadingType2 pdShadingType2;
    private COSArray mockDomainArray;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    public void setUp() {
        pdShadingType2 = mock(PDShadingType2.class);
        mockDomainArray = new COSArray();
        mockDomainArray.add(COSName.getPDFName("0.0")); // Use the static method to get COSName
        mockDomainArray.add(COSName.getPDFName("1.0")); // Use the static method to get COSName
        
        // Create a mock COSDictionary
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Mocking the behavior of getCOSObject() to return the mockCOSDictionary
        when(pdShadingType2.getCOSObject()).thenReturn(mockCOSDictionary);
        
        // Mocking the behavior of getCOSArray(COSName.DOMAIN)
        when(mockCOSDictionary.getCOSArray(COSName.DOMAIN)).thenReturn(mockDomainArray);
    }

    @Test
    public void testGetDomain_ReturnsCorrectDomainValues() {
        // Act
        COSArray domainValues = pdShadingType2.getDomain();

        // Assert
        assertEquals(mockDomainArray, domainValues, "The domain values returned should match the expected domain values.");
    }

    @Test
    public void testGetDomain_CachesDomainValues() {
        // Act
        COSArray firstCallDomainValues = pdShadingType2.getDomain();
        COSArray secondCallDomainValues = pdShadingType2.getDomain();

        // Assert
        assertEquals(firstCallDomainValues, secondCallDomainValues, "Subsequent calls to getDomain should return the cached domain values.");
    }
}