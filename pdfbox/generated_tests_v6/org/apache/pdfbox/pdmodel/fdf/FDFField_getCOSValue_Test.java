import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FDFField_getCOSValue_Test {

    private FDFField field = new FDFField(); // Assuming FDFField is the class under test

    @Test
    public void testGetCOSValueWithCOSName() throws IOException {
        COSBase fieldValue = new COSName("TestName");
        field.setDictionaryObject(COSName.V, fieldValue);
        COSBase result = field.getCOSValue();
        assertEquals(fieldValue, result);
    }

    @Test
    public void testGetCOSValueWithCOSArray() throws IOException {
        COSArray fieldValue = new COSArray();
        fieldValue.add(new COSString("TestString"));
        field.setDictionaryObject(COSName.V, fieldValue);
        COSBase result = field.getCOSValue();
        assertEquals(fieldValue, result);
    }

    @Test
    public void testGetCOSValueWithUnknownType() throws IOException {
        COSBase fieldValue = new COSInteger(123);
        field.setDictionaryObject(COSName.V, fieldValue);
        assertThrows(IOException.class, () -> field.getCOSValue());
    }
}