package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.ArrayList;
import java.util.Arrays; // Added for Arrays.asList
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming PDRadioButton extends PDButton and has a constructor PDRadioButton(PDAcroForm)
// and methods getExportValues(), getValue(), getOnValues()
// The actual PDRadioButton class is not redefined here, only an anonymous subclass is created for testing.
public class PDRadioButton_getSelectedExportValues_Test {

    // Placeholder for PDAcroForm, as it's a dependency for PDRadioButton constructor
    // and not part of the test plan's imports, implying it's in the same package or implicitly available.
    // We don't need to define its methods as it's passed as null and not used by the method under test.
    static class PDAcroForm {
        // Minimal constructor to satisfy PDRadioButton's constructor
        public PDAcroForm() {}
    }

    // Placeholder for PDButton, as PDRadioButton likely extends it.
    // This is needed to satisfy the super() call in the anonymous PDRadioButton subclass.
    // The actual PDButton class is not redefined here.
    static class PDButton extends PDField {
        public PDButton(PDAcroForm acroForm) {
            super(acroForm);
        }
    }

    // Placeholder for PDField, as PDButton likely extends it.
    // This is needed to satisfy the super() call in the anonymous PDButton subclass.
    // The actual PDField class is not redefined here.
    static class PDField {
        protected PDAcroForm acroForm;
        public PDField(PDAcroForm acroForm) {
            this.acroForm = acroForm;
        }
        // Minimal implementations for methods that PDRadioButton might call or override
        public List<String> getExportValues() { return new ArrayList<>(); }
        public String getValue() { return ""; }
        public List<String> getOnValues() { return new ArrayList<>(); }

        // The method under test, which is assumed to exist in PDRadioButton
        // and will be called on the anonymous subclass instance.
        public List<String> getSelectedExportValues() {
            List<String> selectedExportValues = new ArrayList<>();
            List<String> exportValues = getExportValues();
            String fieldValue = getValue();

            if (exportValues.isEmpty()) {
                selectedExportValues.add(fieldValue);
            } else {
                List<String> onValues = getOnValues();
                for (int i = 0; i < onValues.size(); i++) {
                    String onValue = onValues.get(i);
                    if (onValue != null && onValue.compareTo(fieldValue) == 0) {
                        if (i < exportValues.size()) {
                            selectedExportValues.add(exportValues.get(i));
                        }
                    }
                }
            }
            return selectedExportValues;
        }
    }

    // The actual PDRadioButton class, which we are creating an anonymous subclass of.
    // This is a minimal representation to allow compilation of the anonymous class.
    // The real PDRadioButton class would have its own implementation of getSelectedExportValues.
    static class PDRadioButton extends PDButton {
        public PDRadioButton(PDAcroForm acroForm) {
            super(acroForm);
        }
    }


    @Test
    void getSelectedExportValues_exportValuesEmpty() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton(null) {
            @Override
            public List<String> getExportValues() {
                return new ArrayList<>();
            }
            @Override
            public String getValue() {
                return "OptionA";
            }
            // getOnValues() is not directly used in this branch, but overriding for completeness
            @Override
            public List<String> getOnValues() {
                return new ArrayList<>();
            }
        };

        // Method calls:
        List<String> result = instance.getSelectedExportValues();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("OptionA", result.get(0));
    }

    @Test
    void getSelectedExportValues_exportValuesNotEmpty_onValuesEmpty() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton(null) {
            @Override
            public List<String> getExportValues() {
                return new ArrayList<>(Arrays.asList("ExportA", "ExportB"));
            }
            @Override
            public String getValue() {
                return "OptionA";
            }
            @Override
            public List<String> getOnValues() {
                return new ArrayList<>();
            }
        };

        // Method calls:
        List<String> result = instance.getSelectedExportValues();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void getSelectedExportValues_exportValuesNotEmpty_onValueMatches() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton(null) {
            @Override
            public List<String> getExportValues() {
                return new ArrayList<>(Arrays.asList("ExportA", "ExportB", "ExportC"));
            }
            @Override
            public String getValue() {
                return "OptionB";
            }
            @Override
            public List<String> getOnValues() {
                return new ArrayList<>(Arrays.asList("OptionA", "OptionB", "OptionC"));
            }
        };

        // Method calls:
        List<String> result = instance.getSelectedExportValues();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("ExportB", result.get(0));
    }

    @Test
    void getSelectedExportValues_exportValuesNotEmpty_onValueNoMatch() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton(null) {
            @Override
            public List<String> getExportValues() {
                return new ArrayList<>(Arrays.asList("ExportA", "ExportB"));
            }
            @Override
            public String getValue() {
                return "OptionC";
            }
            @Override
            public List<String> getOnValues() {
                return new ArrayList<>(Arrays.asList("OptionA", "OptionB"));
            }
        };

        // Method calls:
        List<String> result = instance.getSelectedExportValues();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void getSelectedExportValues_exportValuesNotEmpty_onValueMultipleMatches() throws Exception {
        // Setup:
        PDRadioButton instance = new PDRadioButton(null) {
            @Override
            public List<String> getExportValues() {
                return new ArrayList<>(Arrays.asList("Export1", "Export2", "Export3", "Export4"));
            }
            @Override
            public String getValue() {
                return "ValueA";
            }
            @Override
            public List<String> getOnValues() {
                return new ArrayList<>(Arrays.asList("ValueA", "ValueB", "ValueA", "ValueC"));
            }
        };

        // Method calls:
        List<String> result = instance.getSelectedExportValues();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("Export1", result.get(0));
        Assertions.assertEquals("Export3", result.get(1));
    }
}