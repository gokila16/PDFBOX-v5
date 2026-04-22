package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDChoice_setSelectedOptionsIndex_Test {

    @Test
    public void setSelectedOptionsIndex_happyPath() throws IOException {
        List<Integer> values = Arrays.asList(0, 1, 2);
        PDChoice choice = new PDChoiceMock(); // Use a mock or subclass of PDChoice
        choice.setSelectedOptionsIndex(values);
        
        COSArray expectedCOSArray = COSArray.ofCOSIntegers(values);
        COSArray actualCOSArray = (COSArray) choice.getCOSObject().getItem(COSName.I);
        
        Assertions.assertEquals(expectedCOSArray, actualCOSArray);
    }

    @Test
    public void setSelectedOptionsIndex_emptyList() throws IOException {
        List<Integer> emptyList = new ArrayList<>();
        PDChoice choice = new PDChoiceMock(); // Use a mock or subclass of PDChoice
        choice.setSelectedOptionsIndex(emptyList);
        
        COSBase actualCOSObject = choice.getCOSObject().getItem(COSName.I);
        
        Assertions.assertNull(actualCOSObject);
    }

    @Test
    public void setSelectedOptionsIndex_notMultiSelect() throws Exception {
        List<Integer> values = Arrays.asList(0);
        PDChoice choice = new PDChoiceMock(); // Use a mock or subclass of PDChoice
        choice.setMultiSelect(false); // Assuming there's a method to set multi-select
        
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            choice.setSelectedOptionsIndex(values);
        });
        
        Assertions.assertEquals("Setting the indices is not allowed for choice fields not allowing multiple selections.", exception.getMessage());
    }
}

// Mock class for PDChoice
class PDChoiceMock extends PDChoice {
    // Implement necessary methods to allow instantiation and testing
}