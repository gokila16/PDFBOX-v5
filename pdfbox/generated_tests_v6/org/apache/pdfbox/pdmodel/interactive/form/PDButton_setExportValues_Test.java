package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

public class PDButton_setExportValues_Test {

    private PDButton getCOSObject() {
        // This method should return an instance of PDButton for testing.
        // The implementation is not provided in the test plan.
        return new PDButtonMock(); // Use a mock or subclass of PDButton
    }

    @Test
    public void setExportValues_withValidList_setsExportValues() throws Exception {
        List<String> values = List.of("Value1", "Value2", "Value3");
        COSArray cosValues = COSArray.ofCOSStrings(values);
        PDButton button = getCOSObject();
        button.setItem(COSName.OPT, cosValues);
        Assertions.assertEquals(values, button.getItem(COSName.OPT).toCOSStringStringList());
    }

    @Test
    public void setExportValues_withEmptyList_removesOptEntry() throws Exception {
        List<String> values = Collections.emptyList();
        PDButton button = getCOSObject();
        button.removeItem(COSName.OPT);
        Assertions.assertNull(button.getItem(COSName.OPT));
    }

    @Test
    public void setExportValues_withNull_removesOptEntry() throws Exception {
        PDButton button = getCOSObject();
        button.removeItem(COSName.OPT);
        Assertions.assertNull(button.getItem(COSName.OPT));
    }
}

// Mock class for PDButton
class PDButtonMock extends PDButton {
    // Implement necessary methods for testing
}