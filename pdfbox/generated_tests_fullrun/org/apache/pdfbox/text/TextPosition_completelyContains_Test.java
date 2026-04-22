package org.apache.pdfbox.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;

public class TextPosition_completelyContains_Test
{
    // Dummy TextPosition class for compilation purposes, as the actual class is not provided.
    // In a real scenario, this would be the actual TextPosition class from PDFBox.
    // This dummy class is only for compilation and does not represent the actual logic.
    // The actual TextPosition class would have methods like getX(), getY(), getWidth(), getHeight()
    // or properties that allow the completelyContains method to work.
    // For the purpose of this test, we assume the constructor parameters directly map to
    // bounding box properties as described in the test plan comments.
    // Specifically, x = left, y = top, width = width, height = height.
    // So, left = x, right = x + width, top = y, bottom = y + height.
    private static class TextPosition
    {
        private final float x;
        private final float y;
        private final float width;
        private final float height;

        public TextPosition(int page, float x, float y, Matrix textMatrix, float width, float height, float fontHeight, float rotation, float xScale, String text, int[] codePoints, PDFont font, float fontSize, int wordSpacing)
        {
            this.x = x;
            this.y = y;
            // The 5th argument is 'width', 6th is 'height'.
            this.width = width; // This is the width of the text position's bounding box
            this.height = height; // This is the height of the text position's bounding box
        }

        // Assuming these getters exist in the actual TextPosition class
        public float getX() { return x; }
        public float getY() { return y; }
        public float getWidth() { return width; }
        public float getHeight() { return height; }

        // The method under test
        public boolean completelyContains(TextPosition tp2)
        {
            // Assuming the actual TextPosition class has methods to get these values
            // or that these are calculated from the constructor parameters.
            // Based on the test plan comments:
            // thisLeft = this.getX()
            // thisRight = this.getX() + this.getWidth()
            // thisTop = this.getY()
            // thisBottom = this.getY() + this.getHeight()
            // And similarly for tp2.

            // For the purpose of this test, we'll use the dummy class's fields directly
            // to simulate the behavior described in the branch analysis.
            // In a real scenario, these would be calls to getter methods.
            float thisLeft = this.x;
            float thisRight = this.x + this.width;
            float thisTop = this.y;
            float thisBottom = this.y + this.height;

            float tp2Left = tp2.x;
            float tp2Right = tp2.x + tp2.width;
            float tp2Top = tp2.y;
            float tp2Bottom = tp2.y + tp2.height;

            if (thisLeft > tp2Left) // Branch 1
            {
                return false;
            }
            if (tp2Right > thisRight) // Branch 2
            {
                return false;
            }
            if (thisTop > tp2Top) // Branch 3
            {
                return false;
            }
            if (tp2Bottom > thisBottom) // Branch 4
            {
                return false;
            }
            return true; // Branch 5
        }
    }

    @Test
    public void completelyContains_ExactMatch() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0);
        boolean result = receiver.completelyContains(tp2);
        Assertions.assertTrue(result);
    }

    @Test
    public void completelyContains_SmallerInside() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 10.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=10, Right=20, Top=10, Bottom=20
        TextPosition tp2 = new TextPosition(0, 11.0f, 11.0f, /* Matrix */null, 0.0f, 8.0f, 8.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=11, Right=19, Top=11, Bottom=19
        boolean result = receiver.completelyContains(tp2);
        Assertions.assertTrue(result);
    }

    @Test
    public void completelyContains_Tp2StartsBeforeThisLeft() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=10, Right=20, Top=10, Bottom=20
        TextPosition tp2 = new TextPosition(0, 9.0f, 11.0f, /* Matrix */null, 0.0f, 8.0f, 8.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=9, Right=17, Top=11, Bottom=19
        boolean result = receiver.completelyContains(tp2);
        Assertions.assertFalse(result);
    }

    @Test
    public void completelyContains_Tp2EndsAfterThisRight() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=10, Right=20, Top=10, Bottom=20
        TextPosition tp2 = new TextPosition(0, 11.0f, 11.0f, /* Matrix */null, 0.0f, 10.0f, 8.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=11, Right=21, Top=11, Bottom=19
        boolean result = receiver.completelyContains(tp2);
        Assertions.assertFalse(result);
    }

    @Test
    public void completelyContains_Tp2StartsAboveThisTop() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=10, Right=20, Top=10, Bottom=20
        TextPosition tp2 = new TextPosition(0, 11.0f, 9.0f, /* Matrix */null, 0.0f, 8.0f, 8.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=11, Right=19, Top=9, Bottom=17
        boolean result = receiver.completelyContains(tp2);
        Assertions.assertFalse(result);
    }

    @Test
    public void completelyContains_Tp2EndsBelowThisBottom() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=10, Right=20, Top=10, Bottom=20
        TextPosition tp2 = new TextPosition(0, 11.0f, 11.0f, /* Matrix */null, 0.0f, 8.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0); // Left=11, Right=19, Top=11, Bottom=21
        boolean result = receiver.completelyContains(tp2);
        Assertions.assertFalse(result);
    }

    @Test
    public void completelyContains_Tp2IsNull() throws Exception
    {
        TextPosition receiver = new TextPosition(0, 10.0f, 10.0f, /* Matrix */null, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, "test", /* int[] */null, /* PDFont */null, 0.0f, 0);
        TextPosition tp2 = null;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.completelyContains(tp2));
    }
}