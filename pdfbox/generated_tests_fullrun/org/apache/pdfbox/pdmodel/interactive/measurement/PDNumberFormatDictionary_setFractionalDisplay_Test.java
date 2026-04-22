package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import java.lang.IllegalArgumentException;

// Assuming PDNumberFormatDictionary is available on the classpath and has a structure similar to:
// public class PDNumberFormatDictionary extends PDObject // or similar base class
// {
//     public static final String FRACTIONAL_DISPLAY_DECIMAL = "D";
//     public static final String FRACTIONAL_DISPLAY_FRACTION = "F";
//     public static final String FRACTIONAL_DISPLAY_ROUND = "R";
//     public static final String FRACTIONAL_DISPLAY_TRUNCATE = "T";
//
//     public PDNumberFormatDictionary() {
//         super(new COSDictionary());
//     }
//
//     public PDNumberFormatDictionary(COSDictionary dictionary) {
//         super(dictionary);
//     }
//
//     public COSDictionary getCOSObject() {
//         return (COSDictionary) super.getCOSObject(); // If extends PDObject
//     }
//
//     public void setFractionalDisplay(String fractionalDisplay) {
//         if (fractionalDisplay == null) {
//             this.getCOSObject().setString("F", null);
//         } else if (FRACTIONAL_DISPLAY_DECIMAL.equals(fractionalDisplay) ||
//                    FRACTIONAL_DISPLAY_FRACTION.equals(fractionalDisplay) ||
//                    FRACTIONAL_DISPLAY_ROUND.equals(fractionalDisplay) ||
//                    FRACTIONAL_DISPLAY_TRUNCATE.equals(fractionalDisplay)) {
//             this.getCOSObject().setString("F", fractionalDisplay);
//         } else {
//             throw new IllegalArgumentException("Invalid fractional display value: " + fractionalDisplay);
//         }
//     }
// }
// And PDObject has a constructor PDObject(COSDictionary) and a getCOSObject() method.

public class PDNumberFormatDictionary_setFractionalDisplay_Test
{
    @Test
    void setFractionalDisplayToNull() throws Exception
    {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        String fractionalDisplay = null;

        // Method calls:
        instance.setFractionalDisplay(fractionalDisplay);

        // Assertions:
        Assertions.assertEquals(null, cosObject.getString("F"));
    }

    @Test
    void setFractionalDisplayToDecimal() throws Exception
    {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        String fractionalDisplay = "D";

        // Method calls:
        instance.setFractionalDisplay(fractionalDisplay);

        // Assertions:
        Assertions.assertEquals("D", cosObject.getString("F"));
    }

    @Test
    void setFractionalDisplayToFraction() throws Exception
    {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        String fractionalDisplay = "F";

        // Method calls:
        instance.setFractionalDisplay(fractionalDisplay);

        // Assertions:
        Assertions.assertEquals("F", cosObject.getString("F"));
    }

    @Test
    void setFractionalDisplayToRound() throws Exception
    {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        String fractionalDisplay = "R";

        // Method calls:
        instance.setFractionalDisplay(fractionalDisplay);

        // Assertions:
        Assertions.assertEquals("R", cosObject.getString("F"));
    }

    @Test
    void setFractionalDisplayToTruncate() throws Exception
    {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        String fractionalDisplay = "T";

        // Method calls:
        instance.setFractionalDisplay(fractionalDisplay);

        // Assertions:
        Assertions.assertEquals("T", cosObject.getString("F"));
    }

    @Test
    void setFractionalDisplayToInvalidValueThrowsException() throws Exception
    {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String fractionalDisplay = "X"; // An invalid value

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setFractionalDisplay(fractionalDisplay));
    }
}