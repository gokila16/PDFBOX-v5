package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespecification.PDSimpleFileSpecification;
import org.apache.pdfbox.pdmodel.fdf.FDFDictionary;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDictionary_writeXML_Test {

    @Test
    void writeXML_emptyFDFDictionary() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("", output.toString());
    }

    @Test
    void writeXML_withFileSpecification() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        PDSimpleFileSpecification fs = new PDSimpleFileSpecification();
        fs.setFile("document.pdf");
        instance.setFile(fs);
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("<f href=\"document.pdf\" />\n", output.toString());
    }

    @Test
    void writeXML_withIDs() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        COSString originalId = new COSString("original_id");
        COSString modifiedId = new COSString("modified_id");
        COSArray ids = new COSArray();
        ids.add(originalId);
        ids.add(modifiedId);
        instance.setID(ids);
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("<ids original=\"6F726967696E616C5F6964\" modified=\"6D6F6469666965645F6964\" />\n", output.toString());
    }

    @Test
    void writeXML_withEmptyFieldsList() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        List<FDFField> fields = new ArrayList<>();
        instance.setFields(fields);
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("", output.toString());
    }

    @Test
    void writeXML_withSingleField() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        FDFField field1 = new FDFField();
        field1.setValue("field1_value");
        List<FDFField> fields = new ArrayList<>();
        fields.add(field1);
        instance.setFields(fields);
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("<fields>\n<field name=\"null\">\n<value>field1_value</value>\n</field>\n</fields>\n", output.toString());
    }

    @Test
    void writeXML_withMultipleFields() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        FDFField field1 = new FDFField();
        field1.setValue("field1_value");
        FDFField field2 = new FDFField();
        field2.setValue("field2_value");
        List<FDFField> fields = new ArrayList<>();
        fields.add(field1);
        fields.add(field2);
        instance.setFields(fields);
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("<fields>\n<field name=\"null\">\n<value>field1_value</value>\n</field>\n<field name=\"null\">\n<value>field2_value</value>\n</field>\n</fields>\n", output.toString());
    }

    @Test
    void writeXML_allElementsPresent() throws IOException {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        PDSimpleFileSpecification fs = new PDSimpleFileSpecification();
        fs.setFile("all_elements.pdf");
        instance.setFile(fs);
        COSString originalId = new COSString("orig");
        COSString modifiedId = new COSString("mod");
        COSArray ids = new COSArray();
        ids.add(originalId);
        ids.add(modifiedId);
        instance.setID(ids);
        FDFField field1 = new FDFField();
        field1.setValue("fieldA");
        FDFField field2 = new FDFField();
        field2.setValue("fieldB");
        List<FDFField> fields = new ArrayList<>();
        fields.add(field1);
        fields.add(field2);
        instance.setFields(fields);
        StringWriter output = new StringWriter();
        // Method calls:
        instance.writeXML(output);
        // Assertions:
        Assertions.assertEquals("<f href=\"all_elements.pdf\" />\n<ids original=\"6F726967\" modified=\"6D6F64\" />\n<fields>\n<field name=\"null\">\n<value>fieldA</value>\n</field>\n<field name=\"null\">\n<value>fieldB</value>\n</field>\n</fields>\n", output.toString());
    }

    @Test
    void writeXML_ioException() throws Exception {
        // Setup:
        FDFDictionary instance = new FDFDictionary();
        PDSimpleFileSpecification fs = new PDSimpleFileSpecification();
        fs.setFile("error.pdf");
        instance.setFile(fs); // Ensure a write operation is attempted
        Writer throwingWriter = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("Test IOException");
            }
            @Override
            public void flush() throws IOException { /* no-op */ }
            @Override
            public void close() throws IOException { /* no-op */ }
        };
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.writeXML(throwingWriter));
    }
}