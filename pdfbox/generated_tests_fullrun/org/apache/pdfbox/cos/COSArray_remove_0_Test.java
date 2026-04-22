package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.function.Executable; // Corrected import for Executable
import org.junit.jupiter.api.Test;

public class COSArray_remove_0_Test
{
    @Test
    void removeElementFromBeginning() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        COSString first = new COSString("first");
        COSString second = new COSString("second");
        COSString third = new COSString("third");
        array.add(first);
        array.add(second);
        array.add(third);

        // Method calls:
        COSBase removed = array.remove(0);

        // Assertions:
        Assertions.assertEquals(first, removed);
        Assertions.assertEquals(2, array.size());
        Assertions.assertEquals(second, array.get(0));
        Assertions.assertEquals(third, array.get(1));
    }

    @Test
    void removeElementFromMiddle() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        COSString first = new COSString("first");
        COSString second = new COSString("second");
        COSString third = new COSString("third");
        array.add(first);
        array.add(second);
        array.add(third);

        // Method calls:
        COSBase removed = array.remove(1);

        // Assertions:
        Assertions.assertEquals(second, removed);
        Assertions.assertEquals(2, array.size());
        Assertions.assertEquals(first, array.get(0));
        Assertions.assertEquals(third, array.get(1));
    }

    @Test
    void removeElementFromEnd() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        COSString first = new COSString("first");
        COSString second = new COSString("second");
        COSString third = new COSString("third");
        array.add(first);
        array.add(second);
        array.add(third);

        // Method calls:
        COSBase removed = array.remove(2);

        // Assertions:
        Assertions.assertEquals(third, removed);
        Assertions.assertEquals(2, array.size());
        Assertions.assertEquals(first, array.get(0));
        Assertions.assertEquals(second, array.get(1));
    }

    @Test
    void removeElementFromSingleElementArray() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        COSString single = new COSString("single");
        array.add(single);

        // Method calls:
        COSBase removed = array.remove(0);

        // Assertions:
        Assertions.assertEquals(single, removed);
        Assertions.assertEquals(0, array.size());
        Assertions.assertTrue(array.size() == 0); // Corrected: COSArray does not have isEmpty(), use size()
    }

    @Test
    void removeWithNegativeIndexThrowsException() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        array.add(new COSString("test"));

        // Method calls:
        Executable executable = () -> array.remove(-1);

        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, executable);
        Assertions.assertEquals(1, array.size());
    }

    @Test
    void removeWithIndexGreaterThanSizeThrowsException() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();
        array.add(new COSString("test"));

        // Method calls:
        Executable executable = () -> array.remove(1);

        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, executable);
        Assertions.assertEquals(1, array.size());
    }

    @Test
    void removeWithIndexOnEmptyArrayThrowsException() throws Exception
    {
        // Setup:
        COSArray array = new COSArray();

        // Method calls:
        Executable executable = () -> array.remove(0);

        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, executable);
        Assertions.assertEquals(0, array.size());
    }
}