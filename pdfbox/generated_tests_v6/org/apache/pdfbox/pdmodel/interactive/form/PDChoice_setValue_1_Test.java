package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDChoice_setValue_1_Test {

    private PDChoice pdChoice = new PDChoiceMock(); // Use a mock or concrete subclass of PDChoice

    @Test
    public void setValue_happyPath() throws IOException {
        List<String> values = new ArrayList<>(Arrays.asList("Option1", "Option2"));
        pdChoice.setMultiSelect(true); // Assuming there's a method to set multi-select
        pdChoice.setOptions(Arrays.asList("Option1", "Option2")); // Assuming there's a method to set options
        pdChoice.setValue(values);
        
        COSBase actualValue = pdChoice.getCOSObject().getItem(COSName.V);
        COSArray expectedValue = COSArray.ofCOSStrings(values);
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Test
    public void setValue_emptyList() throws IOException {
        List<String> values = Collections.emptyList();
        pdChoice.setMultiSelect(true); // Assuming there's a method to set multi-select
        pdChoice.setValue(values);
        
        Assertions.assertNull(pdChoice.getCOSObject().getItem(COSName.V));
    }

    @Test
    public void setValue_invalidOptions() throws Exception {
        List<String> values = new ArrayList<>(Arrays.asList("InvalidOption"));
        pdChoice.setMultiSelect(true); // Assuming there's a method to set multi-select
        pdChoice.setOptions(Arrays.asList("Option1", "Option2")); // Assuming there's a method to set options
        
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> pdChoice.setValue(values));
        Assertions.assertEquals("The values are not contained in the selectable options.", exception.getMessage());
    }
}

// Mock class for PDChoice
class PDChoiceMock extends PDChoice {
    // Implement necessary methods to allow testing
}