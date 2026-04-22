package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.StringWriter;
import java.io.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFField_writeXML_Test {

    @Test
    void testWriteXML_withStringValue() throws IOException {
        // Arrange
        FDFField fdfField = Mockito.mock(FDFField.class);
        Mockito.when(fdfField.getPartialFieldName()).thenReturn("testField");
        Mockito.when(fdfField.getValue()).thenReturn("testValue");
        Mockito.when(fdfField.getRichText()).thenReturn(null);
        Mockito.when(fdfField.getKids()).thenReturn(null);

        StringWriter stringWriter = new StringWriter();
        
        // Act
        fdfField.writeXML(stringWriter);
        
        // Assert
        String expectedOutput = "<field name=\"testField\">\n" +
                                "<value>testValue</value>\n" +
                                "</field>\n";
        assertEquals(expectedOutput, stringWriter.toString());
    }

    @Test
    void testWriteXML_withListValue() throws IOException {
        // Arrange
        FDFField fdfField = Mockito.mock(FDFField.class);
        Mockito.when(fdfField.getPartialFieldName()).thenReturn("testField");
        Mockito.when(fdfField.getValue()).thenReturn(null);
        Mockito.when(fdfField.getRichText()).thenReturn(null);

        // Create mock FDFField instances for the kids
        FDFField kid1 = Mockito.mock(FDFField.class);
        Mockito.when(kid1.getValue()).thenReturn("value1");
        FDFField kid2 = Mockito.mock(FDFField.class);
        Mockito.when(kid2.getValue()).thenReturn("value2");
        
        Mockito.when(fdfField.getKids()).thenReturn(Arrays.asList(kid1, kid2));

        StringWriter stringWriter = new StringWriter();
        
        // Act
        fdfField.writeXML(stringWriter);
        
        // Assert
        String expectedOutput = "<field name=\"testField\">\n" +
                                "<value>value1</value>\n" +
                                "<value>value2</value>\n" +
                                "</field>\n";
        assertEquals(expectedOutput, stringWriter.toString());
    }

    @Test
    void testWriteXML_withRichText() throws IOException {
        // Arrange
        FDFField fdfField = Mockito.mock(FDFField.class);
        Mockito.when(fdfField.getPartialFieldName()).thenReturn("testField");
        Mockito.when(fdfField.getValue()).thenReturn("testValue");
        Mockito.when(fdfField.getRichText()).thenReturn("richTextValue");
        Mockito.when(fdfField.getKids()).thenReturn(null);

        StringWriter stringWriter = new StringWriter();
        
        // Act
        fdfField.writeXML(stringWriter);
        
        // Assert
        String expectedOutput = "<field name=\"testField\">\n" +
                                "<value>testValue</value>\n" +
                                "<value-richtext>richTextValue</value-richtext>\n" +
                                "</field>\n";
        assertEquals(expectedOutput, stringWriter.toString());
    }

    @Test
    void testWriteXML_withChildrenFields() throws IOException {
        // Arrange
        FDFField childField = Mockito.mock(FDFField.class);
        Mockito.when(childField.getPartialFieldName()).thenReturn("childField");
        Mockito.when(childField.getValue()).thenReturn("childValue");
        Mockito.when(childField.getRichText()).thenReturn(null);
        Mockito.when(childField.getKids()).thenReturn(null);

        FDFField fdfField = Mockito.mock(FDFField.class);
        Mockito.when(fdfField.getPartialFieldName()).thenReturn("parentField");
        Mockito.when(fdfField.getValue()).thenReturn("parentValue");
        Mockito.when(fdfField.getRichText()).thenReturn(null);
        Mockito.when(fdfField.getKids()).thenReturn(Arrays.asList(childField));

        StringWriter stringWriter = new StringWriter();
        
        // Act
        fdfField.writeXML(stringWriter);
        
        // Assert
        String expectedOutput = "<field name=\"parentField\">\n" +
                                "<value>parentValue</value>\n" +
                                "<field name=\"childField\">\n" +
                                "<value>childValue</value>\n" +
                                "</field>\n" +
                                "</field>\n";
        assertEquals(expectedOutput, stringWriter.toString());
    }
}