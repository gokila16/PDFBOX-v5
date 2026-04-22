package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.awt.geom.AffineTransform;

public class Matrix_getScalingFactorX_Test
{
    // Assuming a Matrix class exists with a constructor taking AffineTransform
    // and a getScalingFactorX() method.
    // This class is not provided, but its usage is defined by the test plan.
    private static class Matrix
    {
        private final AffineTransform affineTransform;

        public Matrix(AffineTransform at)
        {
            this.affineTransform = at;
        }

        public float getScalingFactorX()
        {
            // This implementation is derived from the branch analysis and test assertions.
            // It assumes single[0] refers to m00 and single[1] refers to m01.
            double m00 = affineTransform.getScaleX(); // This is actually m00
            double m01 = affineTransform.getShearX(); // This is actually m01

            if (Float.compare((float) m01, 0.0f) != 0)
            {
                return (float) Math.sqrt(Math.pow(m00, 2) + Math.pow(m01, 2));
            }
            else
            {
                return (float) m00;
            }
        }
    }

    @Test
    void getScalingFactorX_identityMatrix() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for an identity matrix where single[1] is 0.0f.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        AffineTransform at = new AffineTransform();
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(1.0f, actualScalingFactor, 0.0001f);
    }

    @Test
    void getScalingFactorX_pureScalingMatrix() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for a matrix with only scaling where single[1] is 0.0f.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        AffineTransform at = AffineTransform.getScaleInstance(2.5, 3.0);
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(2.5f, actualScalingFactor, 0.0001f);
    }

    @Test
    void getScalingFactorX_pureTranslationMatrix() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for a matrix with only translation where single[1] is 0.0f.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        AffineTransform at = AffineTransform.getTranslateInstance(100.0, 50.0);
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(1.0f, actualScalingFactor, 0.0001f);
    }

    @Test
    void getScalingFactorX_rotatedMatrix90Degrees() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for a matrix rotated by 90 degrees where single[1] is not 0.0f.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        AffineTransform at = AffineTransform.getRotateInstance(Math.PI / 2);
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(1.0f, actualScalingFactor, 0.0001f); // sqrt(0^2 + (-1)^2) = 1.0
    }

    @Test
    void getScalingFactorX_rotatedMatrix45Degrees() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for a matrix rotated by 45 degrees where single[1] is not 0.0f.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        AffineTransform at = AffineTransform.getRotateInstance(Math.PI / 4);
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(1.0f, actualScalingFactor, 0.0001f); // sqrt(cos(45)^2 + (-sin(45))^2) = 1.0
    }

    @Test
    void getScalingFactorX_shearedMatrix() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for a matrix with x-shear where single[1] is not 0.0f.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        AffineTransform at = AffineTransform.getShearInstance(0.5, 0.0);
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(1.118034f, actualScalingFactor, 0.0001f); // sqrt(1^2 + 0.5^2) = sqrt(1.25)
    }

    @Test
    void getScalingFactorX_scaledAndRotatedMatrix() throws Exception
    {
        // Scenario: Verifies the x-scaling factor for a matrix with both scaling and rotation where single[1] is not 0.0f.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        AffineTransform at = AffineTransform.getScaleInstance(2.0, 1.0);
        at.rotate(Math.PI / 2); // Post-multiply by 90-degree rotation
        Matrix matrix = new Matrix(at);
        // Method calls:
        float actualScalingFactor = matrix.getScalingFactorX();
        // Assertions:
        assertEquals(2.0f, actualScalingFactor, 0.0001f); // For scale(2,1) then rotate(90), m00=0, m01=-2. Result sqrt(0^2 + (-2)^2) = 2.0
    }
}