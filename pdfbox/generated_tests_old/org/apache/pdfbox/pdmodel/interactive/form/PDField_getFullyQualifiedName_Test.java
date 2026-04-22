package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Concrete subclass of PDField for testing purposes
class TestPDField extends PDField {
    private String partialName;
    private PDNonTerminalField parent; // Change to PDNonTerminalField

    public void setPartialName(String name) {
        this.partialName = name;
    }

    public void setParent(PDNonTerminalField parent) { // Change to PDNonTerminalField
        this.parent = parent;
    }

    @Override
    public String getPartialName() {
        return partialName;
    }

    @Override
    public PDNonTerminalField getParent() { // Change return type to PDNonTerminalField
        return parent;
    }

    @Override
    public String getFullyQualifiedName() {
        if (parent == null) {
            return partialName;
        }
        return (parent.getFullyQualifiedName() != null ? parent.getFullyQualifiedName() + "." : "") + partialName;
    }

    @Override
    public void exportFDF() {
        // Implement a simple version of this method for the test to compile
        // This can be a no-op or a simple implementation
    }
}

class PDField_getFullyQualifiedName_Test {

    @Test
    void testGetFullyQualifiedName_WithNoParent() {
        // Arrange
        TestPDField field = new TestPDField();
        field.setPartialName("field1");

        // Act
        String fullyQualifiedName = field.getFullyQualifiedName();

        // Assert
        assertEquals("field1", fullyQualifiedName, "The fully qualified name should be equal to the partial name when there is no parent.");
    }

    @Test
    void testGetFullyQualifiedName_WithParent() {
        // Arrange
        TestPDField parentField = new TestPDField();
        parentField.setPartialName("parentField");

        TestPDField childField = new TestPDField();
        childField.setPartialName("childField");
        childField.setParent(parentField);

        // Act
        String fullyQualifiedName = childField.getFullyQualifiedName();

        // Assert
        assertEquals("parentField.childField", fullyQualifiedName, "The fully qualified name should concatenate the parent and child names.");
    }

    @Test
    void testGetFullyQualifiedName_WithNullPartialName() {
        // Arrange
        TestPDField parentField = new TestPDField();
        parentField.setPartialName("parentField");

        TestPDField childField = new TestPDField();
        childField.setPartialName(null);
        childField.setParent(parentField);

        // Act
        String fullyQualifiedName = childField.getFullyQualifiedName();

        // Assert
        assertEquals("parentField", fullyQualifiedName, "The fully qualified name should be equal to the parent's name when the child's partial name is null.");
    }

    @Test
    void testGetFullyQualifiedName_WithNullParent() {
        // Arrange
        TestPDField field = new TestPDField();
        field.setPartialName(null);

        // Act
        String fullyQualifiedName = field.getFullyQualifiedName();

        // Assert
        assertEquals(null, fullyQualifiedName, "The fully qualified name should be null when both the partial name and parent are null.");
    }
}