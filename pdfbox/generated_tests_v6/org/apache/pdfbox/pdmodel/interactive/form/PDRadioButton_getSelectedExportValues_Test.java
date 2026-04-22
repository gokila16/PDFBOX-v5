package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRadioButton_getSelectedExportValues_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        instance.setExportValues(Arrays.asList("Export1", "Export2", "Export3"));
        instance.setOnValues(Arrays.asList("Value1", "Value2", "Value3")); // Corrected method call
        instance.setValue("Value2");
        Assertions.assertEquals(Arrays.asList("Export2"), instance.getSelectedExportValues());
    }

    @Test
    public void noExportValuesTest() throws Exception {
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        instance.setValue("FieldValue");
        Assertions.assertEquals(Arrays.asList("FieldValue"), instance.getSelectedExportValues());
    }

    @Test
    public void emptyOnValuesTest() throws Exception {
        PDRadioButton instance = new PDRadioButton((PDAcroForm) null);
        instance.setExportValues(Arrays.asList("Export1", "Export2"));
        instance.setOnValues(new ArrayList<>());
        instance.setValue("SomeValue");
        Assertions.assertEquals(Arrays.asList("SomeValue"), instance.getSelectedExportValues());
    }
}