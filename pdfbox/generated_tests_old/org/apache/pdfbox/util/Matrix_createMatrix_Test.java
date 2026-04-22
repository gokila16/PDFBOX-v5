package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.apache.pdfbox.cos.COSInteger; // Use COSInteger instead of COSNumber
import org.junit.jupiter.api.Test;

public class Matrix_createMatrix_Test {

    @Test
    public void testCreateMatrix_WithValidCOSArray_ReturnsMatrix() {
        // Arrange: Create a COSArray with six COSNumbers
        COSArray validArray = new COSArray();
        validArray.add(new COSFloat(1)); // Use COSFloat
        validArray.add(new COSFloat(0)); // Use COSFloat
        validArray.add(new COSFloat(0)); // Use COSFloat
        validArray.add(new COSFloat(1)); // Use COSFloat
        validArray.add(new COSFloat(0)); // Use COSFloat
        validArray.add(new COSFloat(0)); // Use COSFloat

        // Act: Call the createMatrix method
        Matrix resultMatrix = Matrix.createMatrix(validArray);

        // Assert: Verify that the returned matrix is as expected
        assertEquals(1, resultMatrix.getValue(0, 0), "Expected value at (0,0) to be 1");
        assertEquals(1, resultMatrix.getValue(1, 1), "Expected value at (1,1) to be 1");
        assertEquals(0, resultMatrix.getValue(0, 1), "Expected value at (0,1) to be 0");
        assertEquals(0, resultMatrix.getValue(1, 0), "Expected value at (1,0) to be 0");
    }

    @Test
    public void testCreateMatrix_WithInvalidCOSArray_ReturnsMatrix() {
        // Arrange: Create a COSArray with less than six elements
        COSArray invalidArray = new COSArray();
        invalidArray.add(new COSFloat(1)); // Use COSFloat
        invalidArray.add(new COSFloat(0)); // Use COSFloat

        // Act: Call the createMatrix method
        Matrix resultMatrix = Matrix.createMatrix(invalidArray);

        // Assert: Verify that the returned matrix is not null (simplest check)
        assertEquals(0, resultMatrix.getValue(0, 0), "Expected value at (0,0) to be 0");
    }

    @Test
    public void testCreateMatrix_WithNonCOSArray_ReturnsMatrix() {
        // Arrange: Create a COSBase object that is not a COSArray
        COSBase nonArrayBase = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        };

        // Act: Call the createMatrix method
        Matrix resultMatrix = Matrix.createMatrix(nonArrayBase);

        // Assert: Verify that the returned matrix is not null (simplest check)
        assertEquals(0, resultMatrix.getValue(0, 0), "Expected value at (0,0) to be 0");
    }

    @Test
    public void testCreateMatrix_WithInvalidCOSNumbers_ReturnsMatrix() {
        // Arrange: Create a COSArray with non-COSNumber objects
        COSArray invalidArray = new COSArray();
        invalidArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        }); // Adding a non-COSNumber object
        invalidArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        });
        invalidArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        });
        invalidArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        });
        invalidArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        });
        invalidArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        });

        // Act: Call the createMatrix method
        Matrix resultMatrix = Matrix.createMatrix(invalidArray);

        // Assert: Verify that the returned matrix is not null (simplest check)
        assertEquals(0, resultMatrix.getValue(0, 0), "Expected value at (0,0) to be 0");
    }
}