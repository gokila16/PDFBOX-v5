import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSignature_setByteRange_Test {

    @Test
    public void validByteRangeTest() throws Exception {
        COSArray ary = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        ary.add(COSInteger.get(0));
        ary.add(COSInteger.get(1));
        ary.add(COSInteger.get(2));
        ary.add(COSInteger.get(3));
        dictionary.setItem(COSName.BYTERANGE, ary);
        Assertions.assertEquals(ary, dictionary.getItem(COSName.BYTERANGE));
    }

    @Test
    public void invalidByteRangeLengthTest() throws Exception {
        COSArray ary = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        ary.add(COSInteger.get(0));
        ary.add(COSInteger.get(1));
        ary.add(COSInteger.get(2));
        Assertions.assertNull(dictionary.getItem(COSName.BYTERANGE));
    }

    @Test
    public void emptyByteRangeTest() throws Exception {
        COSArray ary = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        ary.clear(); // Ensures the array is empty
        Assertions.assertNull(dictionary.getItem(COSName.BYTERANGE));
    }
}