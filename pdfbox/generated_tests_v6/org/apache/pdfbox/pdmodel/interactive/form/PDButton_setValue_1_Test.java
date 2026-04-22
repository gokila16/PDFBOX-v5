package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MyClass {
    private List<String> exportValues;
    private String selectedValue;

    public MyClass(List<String> exportValues) {
        this.exportValues = exportValues;
    }

    public List<String> getExportValues() {
        return exportValues;
    }

    public String getSelectedValue() {
        return selectedValue;
    }

    public void setValue(int index) throws IOException {
        if (getExportValues().isEmpty() || index < 0 || index >= getExportValues().size()) {
            throw new IllegalArgumentException("index '" + index
                    + "' is not a valid index for the field " + getFullyQualifiedName()
                    + ", valid indices are from 0 to " + (getExportValues().size() - 1));
        }

        updateByValue(String.valueOf(index));
        applyChange();
    }

    private String getFullyQualifiedName() {
        return "MyField";
    }

    private void updateByValue(String value) {
        this.selectedValue = value;
    }

    private void applyChange() {
        // Simulate applying change
    }
}

public class PDButton_setValue_1_Test {

    @Test
    public void testSetValueHappyPath() throws IOException {
        List<String> exportValues = List.of("Option1", "Option2", "Option3");
        MyClass instance = new MyClass(exportValues);
        instance.setValue(1);
        Assertions.assertEquals("Option2", instance.getSelectedValue());
    }

    @Test
    public void testSetValueInvalidIndex() throws Exception {
        List<String> exportValues = List.of("Option1", "Option2", "Option3");
        MyClass instance = new MyClass(exportValues);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setValue(-1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setValue(3));
    }

    @Test
    public void testSetValueEmptyExportValues() throws Exception {
        List<String> exportValues = Collections.emptyList();
        MyClass instance = new MyClass(exportValues);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setValue(0));
    }
}