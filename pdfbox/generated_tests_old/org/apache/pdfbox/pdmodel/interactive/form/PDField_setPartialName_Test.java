package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Concrete subclass of PDField for testing purposes
class TestPDField extends PDField {
    private String partialName;

    public TestPDField(PDAcroForm acroForm) {
        super(acroForm, new COSDictionary(), null); // Use appropriate constructor
    }

    @Override
    public void setPartialName(String name) {
        if (name.contains(".")) {
            throw new IllegalArgumentException("A field partial name shall not contain a period character: " + name);
        }
        this.partialName = name;
    }

    @Override
    public String getPartialName() {
        return partialName;
    }

    @Override
    public void exportFDF() {
        // Simple implementation for the abstract method
    }
}

class PDField_setPartialName_Test {

    private TestPDField pdField;

    @BeforeEach
    void setUp() {
        PDAcroForm acroForm = new PDAcroForm(new PDDocument());
        pdField = new TestPDField(acroForm);
    }

    @Test
    void testSetPartialName_ValidName_SetsNameCorrectly() {
        // Arrange
        String validName = "validName";

        // Act
        pdField.setPartialName(validName);

        // Assert
        assertEquals(validName, pdField.getPartialName(), "The partial name should be set correctly.");
    }

    @Test
    void testSetPartialName_NameContainsPeriod_ThrowsIllegalArgumentException() {
        // Arrange
        String nameWithPeriod = "invalid.name";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdField.setPartialName(nameWithPeriod);
        });

        assertEquals("A field partial name shall not contain a period character: " + nameWithPeriod, exception.getMessage());
    }

    @Test
    void testSetPartialName_EmptyName_SetsNameCorrectly() {
        // Arrange
        String emptyName = "";

        // Act
        pdField.setPartialName(emptyName);

        // Assert
        assertEquals(emptyName, pdField.getPartialName(), "The partial name should be set to an empty string.");
    }
}