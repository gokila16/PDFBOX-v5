package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

// Minimal COSNumber for compilation and testing purposes
// In a real project, this would be the actual COSNumber class from the PDFBox library.
public class COSNumber { // Changed to public
    private final int value;

    private COSNumber(int value) {
        this.value = value;
    }

    public static COSNumber get(String value) {
        // Simplified for testing, assumes valid integer string
        return new COSNumber(Integer.parseInt(value));
    }

    public int intValue() {
        return value;
    }
}

// Minimal COSArray for compilation and testing purposes
// In a real project, this would be the actual COSArray class from the PDFBox library.
public class COSArray { // Changed to public
    private final List<Object> objects;

    public COSArray(List<Object> initialObjects) {
        // Make a defensive copy to ensure immutability from external changes
        this.objects = new ArrayList<>(initialObjects);
    }

    public int size() {
        return objects.size();
    }

    // The method under test, copied verbatim from the plan
    public int getInt( int index, int defaultValue ) {
        int retval = defaultValue;
        if ( index < size() )
        {
            Object obj = objects.get( index );
            if( obj instanceof COSNumber )
            {
                retval = ((COSNumber)obj).intValue();
            }
        }
        return retval;
    }
}

public class COSArray_getInt_Test {

    @Test
    void getInt_validIndex_cosNumber_returnsIntValue() throws Exception {
        // Setup:
        COSNumber cosNum = COSNumber.get("123");
        List<Object> initialObjects = new ArrayList<>();
        initialObjects.add(cosNum);
        COSArray cosArray = new COSArray(initialObjects);
        // Method calls:
        int result = cosArray.getInt(0, 999);
        // Assertions:
        assertEquals(123, result);
    }

    @Test
    void getInt_validIndex_nonCosNumber_returnsDefault() throws Exception {
        // Setup:
        String nonCosNum = "hello";
        List<Object> initialObjects = new ArrayList<>();
        initialObjects.add(nonCosNum);
        COSArray cosArray = new COSArray(initialObjects);
        // Method calls:
        int result = cosArray.getInt(0, 999);
        // Assertions:
        assertEquals(999, result);
    }

    @Test
    void getInt_validIndex_null_returnsDefault() throws Exception {
        // Setup:
        List<Object> initialObjects = new ArrayList<>();
        initialObjects.add(null);
        COSArray cosArray = new COSArray(initialObjects);
        // Method calls:
        int result = cosArray.getInt(0, 999);
        // Assertions:
        assertEquals(999, result);
    }

    @Test
    void getInt_outOfBoundsIndex_returnsDefault() throws Exception {
        // Setup:
        COSNumber cosNum = COSNumber.get("123");
        List<Object> initialObjects = new ArrayList<>();
        initialObjects.add(cosNum); // Array size is 1
        COSArray cosArray = new COSArray(initialObjects);
        // Method calls:
        int result = cosArray.getInt(1, 999); // Index 1 is out of bounds
        // Assertions:
        assertEquals(999, result);
    }

    @Test
    void getInt_negativeIndex_returnsDefault() throws Exception {
        // Setup:
        COSNumber cosNum = COSNumber.get("123");
        List<Object> initialObjects = new ArrayList<>();
        initialObjects.add(cosNum);
        COSArray cosArray = new COSArray(initialObjects);
        // Method calls:
        int result = cosArray.getInt(-1, 999);
        // Assertions:
        assertEquals(999, result);
    }

    @Test
    void getInt_emptyArray_returnsDefault() throws Exception {
        // Setup:
        List<Object> initialObjects = new ArrayList<>();
        COSArray cosArray = new COSArray(initialObjects);
        // Method calls:
        int result = cosArray.getInt(0, 999);
        // Assertions:
        assertEquals(999, result);
    }
}