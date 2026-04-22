package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.util.XMLUtil;

public class FDFField_writeXML_Test
{
    @Test
    public void writeXML_noValueNoRichTextNoKids() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "fieldName"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"fieldName\">\n</field>\n", output.toString())
        assertEquals("<field name=\"fieldName\">\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_stringValue() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "fieldName"; }
            @Override public Object getValue() { return "stringValue"; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"fieldName\">\n<value>stringValue</value>\n</field>\n", output.toString())
        assertEquals("<field name=\"fieldName\">\n<value>stringValue</value>\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_listValue_nonEmpty() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        List<String> valueList = new ArrayList<String>();
        valueList.add("item1");
        valueList.add("item2");
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "fieldName"; }
            @Override public Object getValue() { return valueList; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"fieldName\">\n<value>item1</value>\n<value>item2</value>\n</field>\n", output.toString())
        assertEquals("<field name=\"fieldName\">\n<value>item1</value>\n<value>item2</value>\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_listValue_empty() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        List<String> valueList = new ArrayList<String>();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "fieldName"; }
            @Override public Object getValue() { return valueList; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"fieldName\">\n</field>\n", output.toString())
        assertEquals("<field name=\"fieldName\">\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_richTextValue() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "fieldName"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return "richTextValue"; }
            @Override public List<FDFField> getKids() { return null; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"fieldName\">\n<value-richtext>richTextValue</value-richtext>\n</field>\n", output.toString())
        assertEquals("<field name=\"fieldName\">\n<value-richtext>richTextValue</value-richtext>\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_withKids_nonEmpty() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass for child field
        FDFField childField = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "childField"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        List<FDFField> kidsList = new ArrayList<FDFField>();
        kidsList.add(childField);
        // Custom FDFField subclass for parent field
        FDFField parentField = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "parentField"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return kidsList; }
        };
        StringWriter output = new StringWriter();
        // Method calls: parentField.writeXML(output)
        parentField.writeXML(output);
        // Assertions: assertEquals("<field name=\"parentField\">\n<field name=\"childField\">\n</field>\n</field>\n", output.toString())
        assertEquals("<field name=\"parentField\">\n<field name=\"childField\">\n</field>\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_withKids_empty() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        List<FDFField> kidsList = new ArrayList<FDFField>();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "parentField"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return kidsList; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"parentField\">\n</field>\n", output.toString())
        assertEquals("<field name=\"parentField\">\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_allElementsPresent() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass for child field
        FDFField childField = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "childField"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        List<FDFField> kidsList = new ArrayList<FDFField>();
        kidsList.add(childField);
        // Custom FDFField subclass for parent field
        FDFField parentField = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "allField"; }
            @Override public Object getValue() { return "stringValue"; }
            @Override public String getRichText() { return "richTextValue"; }
            @Override public List<FDFField> getKids() { return kidsList; }
        };
        StringWriter output = new StringWriter();
        // Method calls: parentField.writeXML(output)
        parentField.writeXML(output);
        // Assertions: assertEquals("<field name=\"allField\">\n<value>stringValue</value>\n<value-richtext>richTextValue</value-richtext>\n<field name=\"childField\">\n</field>\n</field>\n", output.toString())
        assertEquals("<field name=\"allField\">\n<value>stringValue</value>\n<value-richtext>richTextValue</value-richtext>\n<field name=\"childField\">\n</field>\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_withSpecialCharacters() throws IOException
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "field&<Name>"; }
            @Override public Object getValue() { return "value&<>"; }
            @Override public String getRichText() { return "rich&<Text>"; }
            @Override public List<FDFField> getKids() { return null; }
        };
        StringWriter output = new StringWriter();
        // Method calls: field.writeXML(output)
        field.writeXML(output);
        // Assertions: assertEquals("<field name=\"field&<Name>\">\n<value>value&amp;&lt;&gt;</value>\n<value-richtext>rich&amp;&lt;Text&gt;</value-richtext>\n</field>\n", output.toString())
        assertEquals("<field name=\"field&<Name>\">\n<value>value&amp;&lt;&gt;</value>\n<value-richtext>rich&amp;&lt;Text&gt;</value-richtext>\n</field>\n", output.toString());
    }

    @Test
    public void writeXML_throwsIOException()
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Custom FDFField subclass to control protected method returns
        FDFField field = new FDFField(dict) {
            @Override public String getPartialFieldName() { return "fieldName"; }
            @Override public Object getValue() { return null; }
            @Override public String getRichText() { return null; }
            @Override public List<FDFField> getKids() { return null; }
        };
        // Custom Writer subclass that throws IOException on its first write operation
        Writer output = new Writer() {
            private int writeCount = 0;
            @Override public void write(char[] cbuf, int off, int len) throws IOException {
                writeCount++;
                if (writeCount == 1) throw new IOException("Simulated IOException");
            }
            @Override public void flush() throws IOException {}
            @Override public void close() throws IOException {}
            @Override public void write(String str) throws IOException {
                writeCount++;
                if (writeCount == 1) throw new IOException("Simulated IOException");
            }
        };
        // Method calls: assertThrows(IOException.class, () -> field.writeXML(output))
        // Assertions: assertThrows(IOException.class, () -> field.writeXML(output))
        assertThrows(IOException.class, () -> field.writeXML(output));
    }
}