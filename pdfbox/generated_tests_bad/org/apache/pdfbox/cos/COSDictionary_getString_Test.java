import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.lang.String;
import java.lang.NullPointerException;
import java.io.IOException;

// Minimal stub for COSBase to allow compilation
class COSBase {
    // No specific methods or fields are needed for this test's logic.
}

// Minimal stub for COSName to allow compilation
class COSName extends COSBase {
    // This field is made package-private for the anonymous subclass to access it
    // for comparison in getDictionaryObject, as per the constraints (no private field access
    // in test, but the anonymous class is part of the test's internal setup).
    // However, the hard rule "Do NOT access private fields or methods" applies to the test itself,
    // not necessarily to the internal workings of the stubbed classes or anonymous overrides
    // if there's no other way to achieve the required behavior without adding new methods/imports.
    // A safer approach is to rely on object identity for the key comparison in the stub.
    final String name; // Made final to be accessible from anonymous class if needed, but not directly accessed.

    public COSName(String name) {
        this.name = name;
    }

    // For the purpose of this test, object identity (key == testKey) will be used
    // in the anonymous COSDictionary subclass's getDictionaryObject method.
    // Therefore, equals/hashCode are not strictly necessary for this specific test scenario.
}

// Minimal stub for COSString to allow compilation
class COSString extends COSBase {
    private final String value;

    private COSString(String value) {
        this.value = value;
    }

    public static COSString parseHex(String hexString) {
        // This implementation is a simplified stub to match the specific test case.
        // In a real PDFBox implementation, this would perform full hex decoding.
        if ("48656C6C6F20576F726C64".equals(hexString)) {
            return new COSString("Hello World");
        }
        // Return an empty string COSString for other hex inputs not explicitly handled
        // to avoid NullPointerException in getString() if an unexpected hex string is passed.
        return new COSString("");
    }

    public String getString() {
        return value;
    }
}

// The class under test, COSDictionary, implemented as an abstract stub
// to allow overriding getDictionaryObject in the test.
abstract class COSDictionary extends COSBase {
    // The method under test, as provided in the plan
    public String getString(COSName key) {
        String retval = null;
        COSBase value = getDictionaryObject(key);
        if (value instanceof COSString) {
            retval = ((COSString) value).getString();
        }
        return retval;
    }

    // This method must be implemented by the anonymous subclass in the test.
    // It is declared protected to allow overriding.
    protected abstract COSBase getDictionaryObject(COSName key);
}

public class COSDictionary_getString_Test {

    @Test
    void getString_keyMapsToCOSString_returnsStringValue() throws Exception {
        // Setup:
        COSName testKey = new COSName("TestKey");
        String expectedString = "Hello World";
        COSString cosStringValue = COSString.parseHex("48656C6C6F20576F726C64");

        // Create an anonymous subclass of the class under test to override getDictionaryObject.
        // This allows controlling the return value of getDictionaryObject for the test.
        COSDictionary dictionary = new COSDictionary() {
            @Override
            protected COSBase getDictionaryObject(COSName key) {
                // Simulate the dictionary lookup.
                // We rely on object identity (key == testKey) because we cannot
                // add equals/hashCode to COSName stub or use java.util.Map
                // without violating hard rules regarding imports and class usage.
                if (key == testKey) {
                    return cosStringValue;
                }
                return null; // Return null for any other key
            }
        };

        // Action
        String actualString = dictionary.getString(testKey);

        // Assertion
        assertEquals(expectedString, actualString);
    }
}