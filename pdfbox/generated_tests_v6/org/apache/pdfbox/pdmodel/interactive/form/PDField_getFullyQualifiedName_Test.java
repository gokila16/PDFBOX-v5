package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDField_getFullyQualifiedName_Test {

    @Test
    public void testGetFullyQualifiedNameWithParent() throws IOException {
        PDField parentField = new PDFieldMock("parentName");
        PDField childField = new PDFieldMock("childName");
        childField.setParent(parentField);
        String result = childField.getFullyQualifiedName();
        Assertions.assertEquals("parentName.childName", result);
    }

    @Test
    public void testGetFullyQualifiedNameWithoutParent() throws IOException {
        PDField field = new PDFieldMock("fieldName");
        String result = field.getFullyQualifiedName();
        Assertions.assertEquals("fieldName", result);
    }

    @Test
    public void testGetFullyQualifiedNameWithNullFinalName() throws IOException {
        PDField parentField = new PDFieldMock("parentName");
        PDField childField = new PDFieldMock((String) null);
        childField.setParent(parentField);
        String result = childField.getFullyQualifiedName();
        Assertions.assertEquals("parentName", result);
    }

    private static class PDFieldMock extends PDField {
        private String name;

        PDFieldMock(String name) {
            super();
            this.name = name;
        }

        @Override
        public String getPartialName() {
            return name;
        }

        @Override
        public void setParent(PDField parent) {
            super.setParent(parent);
        }
    }
}