package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.lang.Float;
import java.lang.Number;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PDCIDFontType0_getFontMatrix_Test {

    @Test
    void getFontMatrix_cachedValueReturned() throws Exception {
        // Scenario: Verifies that the method returns the cached Matrix object on subsequent calls.
        // Covers branches: Branch 1 (false)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is not null and cidFont.getFontMatrix() returns a List<Number> of size 6.
        // Example numbers for initial population: [1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f]
        List<Number> numbers = new ArrayList<>();
        numbers.add(Float.valueOf(1.0f));
        numbers.add(Float.valueOf(2.0f));
        numbers.add(Float.valueOf(3.0f));
        numbers.add(Float.valueOf(4.0f));
        numbers.add(Float.valueOf(5.0f));
        numbers.add(Float.valueOf(6.0f));

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                // Accessing protected field 'descendantFont' in anonymous subclass
                this.descendantFont = new PDCIDFont(null, null) {
                    @Override
                    public List<Number> getFontMatrix() {
                        return numbers;
                    }
                };
            }
        };

        // Method calls:
        Matrix firstMatrix = instance.getFontMatrix();
        Matrix secondMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(firstMatrix);
        assertSame(firstMatrix, secondMatrix);
        float[][] values = firstMatrix.getValues();
        assertEquals(1.0f, values[0][0]);
        assertEquals(2.0f, values[0][1]);
        assertEquals(0.0f, values[0][2]);
        assertEquals(3.0f, values[1][0]);
        assertEquals(4.0f, values[1][1]);
        assertEquals(0.0f, values[1][2]);
        assertEquals(5.0f, values[2][0]);
        assertEquals(6.0f, values[2][1]);
        assertEquals(1.0f, values[2][2]);
    }

    @Test
    void getFontMatrix_cidFontReturnsValidMatrix() throws Exception {
        // Scenario: Verifies that the method correctly creates a Matrix when cidFont is present and returns a valid list of 6 numbers.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 5 (true)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is not null and cidFont.getFontMatrix() returns a List<Number> of size 6.
        List<Number> numbers = new ArrayList<>();
        numbers.add(Float.valueOf(1.0f));
        numbers.add(Float.valueOf(2.0f));
        numbers.add(Float.valueOf(3.0f));
        numbers.add(Float.valueOf(4.0f));
        numbers.add(Float.valueOf(5.0f));
        numbers.add(Float.valueOf(6.0f));

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                // Accessing protected field 'descendantFont' in anonymous subclass
                this.descendantFont = new PDCIDFont(null, null) {
                    @Override
                    public List<Number> getFontMatrix() {
                        return numbers;
                    }
                };
            }
        };

        // Method calls:
        Matrix actualMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(actualMatrix);
        float[][] values = actualMatrix.getValues();
        assertEquals(1.0f, values[0][0]);
        assertEquals(2.0f, values[0][1]);
        assertEquals(0.0f, values[0][2]);
        assertEquals(3.0f, values[1][0]);
        assertEquals(4.0f, values[1][1]);
        assertEquals(0.0f, values[1][2]);
        assertEquals(5.0f, values[2][0]);
        assertEquals(6.0f, values[2][1]);
        assertEquals(1.0f, values[2][2]);
    }

    @Test
    void getFontMatrix_cidFontReturnsInvalidMatrix() throws Exception {
        // Scenario: Verifies that the method returns a default Matrix when cidFont is present but returns a null or invalid size list of numbers.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 5 (false)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is not null and cidFont.getFontMatrix() returns null or a List<Number> not of size 6 (e.g., size 5).
        List<Number> numbers = new ArrayList<>();
        numbers.add(Float.valueOf(1.0f));
        numbers.add(Float.valueOf(2.0f));
        numbers.add(Float.valueOf(3.0f));
        numbers.add(Float.valueOf(4.0f));
        numbers.add(Float.valueOf(5.0f)); // Size 5, not 6

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                // Accessing protected field 'descendantFont' in anonymous subclass
                this.descendantFont = new PDCIDFont(null, null) {
                    @Override
                    public List<Number> getFontMatrix() {
                        return numbers; // Returns list of size 5
                    }
                };
            }
        };

        // Method calls:
        Matrix actualMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(actualMatrix);
        float[][] values = actualMatrix.getValues();
        assertEquals(0.001f, values[0][0]);
        assertEquals(0.0f, values[0][1]);
        assertEquals(0.0f, values[0][2]);
        assertEquals(0.0f, values[1][0]);
        assertEquals(0.001f, values[1][1]);
        assertEquals(0.0f, values[1][2]);
        assertEquals(0.0f, values[2][0]);
        assertEquals(0.0f, values[2][1]);
        assertEquals(1.0f, values[2][2]);
    }

    @Test
    void getFontMatrix_t1FontReturnsValidMatrix() throws Exception {
        // Scenario: Verifies that the method correctly creates a Matrix when cidFont is null, t1Font is present, and returns a valid list of 6 numbers.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (try block succeeds), Branch 5 (true)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is null, t1Font is not null, and t1Font.getFontMatrix() returns a List<Number> of size 6.
        List<Number> numbers = new ArrayList<>();
        numbers.add(Float.valueOf(7.0f));
        numbers.add(Float.valueOf(8.0f));
        numbers.add(Float.valueOf(9.0f));
        numbers.add(Float.valueOf(10.0f));
        numbers.add(Float.valueOf(11.0f));
        numbers.add(Float.valueOf(12.0f));

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                this.descendantFont = null; // Ensure cidFont is null
                // Accessing protected field 'type1Font' in anonymous subclass
                this.type1Font = new PDType1Font(null) {
                    @Override
                    public List<Number> getFontMatrix() throws IOException {
                        return numbers;
                    }
                };
            }
        };

        // Method calls:
        Matrix actualMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(actualMatrix);
        float[][] values = actualMatrix.getValues();
        assertEquals(7.0f, values[0][0]);
        assertEquals(8.0f, values[0][1]);
        assertEquals(0.0f, values[0][2]);
        assertEquals(9.0f, values[1][0]);
        assertEquals(10.0f, values[1][1]);
        assertEquals(0.0f, values[1][2]);
        assertEquals(11.0f, values[2][0]);
        assertEquals(12.0f, values[2][1]);
        assertEquals(1.0f, values[2][2]);
    }

    @Test
    void getFontMatrix_t1FontReturnsInvalidMatrix() throws Exception {
        // Scenario: Verifies that the method returns a default Matrix when cidFont is null, t1Font is present, but returns a null or invalid size list of numbers.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (try block succeeds), Branch 5 (false)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is null, t1Font is not null, and t1Font.getFontMatrix() returns null or a List<Number> not of size 6 (e.g., size 0).
        List<Number> numbers = new ArrayList<>(); // Empty list

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                this.descendantFont = null; // Ensure cidFont is null
                // Accessing protected field 'type1Font' in anonymous subclass
                this.type1Font = new PDType1Font(null) {
                    @Override
                    public List<Number> getFontMatrix() throws IOException {
                        return numbers; // Returns empty list
                    }
                };
            }
        };

        // Method calls:
        Matrix actualMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(actualMatrix);
        float[][] values = actualMatrix.getValues();
        assertEquals(0.001f, values[0][0]);
        assertEquals(0.0f, values[0][1]);
        assertEquals(0.0f, values[0][2]);
        assertEquals(0.0f, values[1][0]);
        assertEquals(0.001f, values[1][1]);
        assertEquals(0.0f, values[1][2]);
        assertEquals(0.0f, values[2][0]);
        assertEquals(0.0f, values[2][1]);
        assertEquals(1.0f, values[2][2]);
    }

    @Test
    void getFontMatrix_t1FontThrowsIOException() throws Exception {
        // Scenario: Verifies that the method returns a default Matrix when cidFont is null, t1Font is present, and t1Font.getFontMatrix() throws an IOException.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (try block throws IOException), Branch 4 (catch block, early return)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is null, t1Font is not null, and t1Font.getFontMatrix() throws an IOException.

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                this.descendantFont = null; // Ensure cidFont is null
                // Accessing protected field 'type1Font' in anonymous subclass
                this.type1Font = new PDType1Font(null) {
                    @Override
                    public List<Number> getFontMatrix() throws IOException {
                        throw new IOException("Simulated IOException from PDType1Font.getFontMatrix()");
                    }
                };
            }
        };

        // Method calls:
        Matrix actualMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(actualMatrix);
        float[][] values = actualMatrix.getValues();
        assertEquals(0.001f, values[0][0]);
        assertEquals(0.0f, values[0][1]);
        assertEquals(0.0f, values[0][2]);
        assertEquals(0.0f, values[1][0]);
        assertEquals(0.001f, values[1][1]);
        assertEquals(0.0f, values[1][2]);
        assertEquals(0.0f, values[2][0]);
        assertEquals(0.0f, values[2][1]);
        assertEquals(1.0f, values[2][2]);
    }

    @Test
    void getFontMatrix_t1FontThrowsNonIOException() throws Exception {
        // Scenario: Verifies that the method re-throws a non-IOException (e.g., NullPointerException) when cidFont is null, t1Font is present, and t1Font.getFontMatrix() throws such an exception.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (try block throws non-IOException)
        // Setup:
        // PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        // TODO: Setup instance such that cidFont is null, t1Font is not null, and t1Font.getFontMatrix() throws a NullPointerException.

        PDCIDFontType0 instance = new PDCIDFontType0(null, null) {
            {
                this.descendantFont = null; // Ensure cidFont is null
                // Accessing protected field 'type1Font' in anonymous subclass
                this.type1Font = new PDType1Font(null) {
                    @Override
                    public List<Number> getFontMatrix() throws IOException {
                        throw new NullPointerException("Simulated NullPointerException from PDType1Font.getFontMatrix()");
                    }
                };
            }
        };

        // Method calls:
        // No direct method call, assertThrows handles it.
        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.getFontMatrix());
    }
}