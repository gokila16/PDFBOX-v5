import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class COSDictionary_removeItem_Test {

    @Test
    void removeItemExistingPredefinedKey() throws Exception {
        // Setup:
        COSName keyXFA = COSName.XFA;
        COSBase valueXFA = new COSString("XFAValue");
        COSName keyOther = new COSName("OtherKey");
        COSBase valueOther = new COSString("OtherValue");
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(keyXFA, valueXFA);
        cosDictionary.setItem(keyOther, valueOther);

        // Method calls:
        cosDictionary.removeItem(keyXFA);

        // Assertions:
        Assertions.assertNull(cosDictionary.getItem(keyXFA));
        Assertions.assertNotNull(cosDictionary.getItem(keyOther));
        Assertions.assertEquals(1, cosDictionary.size());
    }

    @Test
    void removeItemNonExistingKey() throws Exception {
        // Setup:
        COSName key1 = new COSName("Key1");
        COSBase value1 = new COSString("Value1");
        COSName nonExistingKey = new COSName("NonExistingKey");
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(key1, value1);

        // Method calls:
        cosDictionary.removeItem(nonExistingKey);

        // Assertions:
        Assertions.assertNotNull(cosDictionary.getItem(key1));
        Assertions.assertEquals(1, cosDictionary.size());
    }

    @Test
    void removeItemNullKey() throws Exception {
        // Setup:
        COSName key1 = new COSName("Key1");
        COSBase value1 = new COSString("Value1");
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(key1, value1);

        // Method calls:
        cosDictionary.removeItem((COSName) null);

        // Assertions:
        Assertions.assertNotNull(cosDictionary.getItem(key1));
        Assertions.assertEquals(1, cosDictionary.size());
        Assertions.assertDoesNotThrow(() -> cosDictionary.removeItem((COSName) null));
    }
}