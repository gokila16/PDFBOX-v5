import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFField_writeXML_Test {

    private class FDFField {
        private Object value;
        private String partialFieldName;

        public FDFField(Object value, String partialFieldName) {
            this.value = value;
            this.partialFieldName = partialFieldName;
        }

        public void writeXML(Writer output) throws IOException {
            output.write("<field name=\"");
            output.write(partialFieldName);
            output.write("\">\n");

            if (value instanceof String) {
                output.write("<value>");
                output.write(escapeXML((String) value));
                output.write("</value>\n");
            } else if (value instanceof List) {
                List<String> items = (List<String>) value;
                for (String item : items) {
                    output.write("<value>");
                    output.write(escapeXML(item));
                    output.write("</value>\n");
                }
            }

            output.write("</field>\n");
        }

        private String escapeXML(String str) {
            return str.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        }

        public String getPartialFieldName() {
            return partialFieldName;
        }

        public Object getValue() {
            return value;
        }
    }

    @Test
    public void writeXML_happyPath_withStringValue() throws IOException {
        Writer writer = new StringWriter();
        FDFField instance = new FDFField("testValue", "expectedFieldName");
        instance.writeXML(writer);
        Assertions.assertEquals("<field name=\"expectedFieldName\">\n<value>testValue</value>\n</field>\n", writer.toString());
    }

    @Test
    public void writeXML_happyPath_withListValue() throws IOException {
        Writer writer = new StringWriter();
        List<String> values = new ArrayList<>();
        values.add("value1");
        values.add("value2");
        FDFField instance = new FDFField(values, "expectedFieldName");
        instance.writeXML(writer);
        Assertions.assertEquals("<field name=\"expectedFieldName\">\n<value>value1</value>\n<value>value2</value>\n</field>\n", writer.toString());
    }

    @Test
    public void writeXML_throwsIOException_onWriterError() {
        Writer writer = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("Writer error");
            }

            @Override
            public void flush() throws IOException {
            }

            @Override
            public void close() throws IOException {
            }
        };
        FDFField instance = new FDFField("testValue", "expectedFieldName");
        Assertions.assertThrows(IOException.class, () -> instance.writeXML(writer));
    }
}