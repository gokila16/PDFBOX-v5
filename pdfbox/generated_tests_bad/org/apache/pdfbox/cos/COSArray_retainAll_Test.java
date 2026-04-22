package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;

// Concrete implementation for COSBase, which is abstract in PDFBox.
// This allows us to create instances for testing.
// TestCOSBase must extend COSBase to be considered a COSBase for the getCOSObject() return type.
// It also needs to implement the abstract methods of COSBase.
class TestCOSBase extends COSBase { // FIX: Changed 'implements COSObjectable' to 'extends COSBase'
    private final String id;

    public TestCOSBase(String id) {
        this.id = id;
    }

    // FIX: Removed getCOSObject() method. It is inherited from COSBase, which implements COSObjectable
    // and returns 'this'.

    // FIX: Added implementation for the abstract method 'accept' from COSBase.
    @Override
    public void accept(COSVisitor visitor) throws IOException {
        // Minimal implementation for testing purposes, as COSVisitor is not part of the test scope.
        // In a real scenario, this would involve visiting the object.
    }
} // This closing brace was missing, causing the "reached end of file while parsing" error.

public class COSArray_retainAll_Test {

    @Test
    void testRetainAllEmptyList() throws Exception {
        COSArray array = new COSArray();
        array.add(new TestCOSBase("1"));
        array.add(new TestCOSBase("2"));

        Collection<COSBase> emptyList = new ArrayList<>();
        array.retainAll(emptyList);

        Assertions.assertTrue(array.isEmpty());
    }

    @Test
    void testRetainAllSomeElements() throws Exception {
        COSArray array = new COSArray();
        TestCOSBase obj1 = new TestCOSBase("1");
        TestCOSBase obj2 = new TestCOSBase("2");
        TestCOSBase obj3 = new TestCOSBase("3");
        array.add(obj1);
        array.add(obj2);
        array.add(obj3);

        Collection<COSBase> toRetain = new ArrayList<>();
        toRetain.add(obj1);
        toRetain.add(obj3);

        array.retainAll(toRetain);

        Assertions.assertEquals(2, array.size());
        Assertions.assertTrue(array.contains(obj1));
        Assertions.assertFalse(array.contains(obj2));
        Assertions.assertTrue(array.contains(obj3));
    }

    @Test
    void testRetainAllAllElements() throws Exception {
        COSArray array = new COSArray();
        TestCOSBase obj1 = new TestCOSBase("1");
        TestCOSBase obj2 = new TestCOSBase("2");
        array.add(obj1);
        array.add(obj2);

        Collection<COSBase> toRetain = new ArrayList<>();
        toRetain.add(obj1);
        toRetain.add(obj2);

        array.retainAll(toRetain);

        Assertions.assertEquals(2, array.size());
        Assertions.assertTrue(array.contains(obj1));
        Assertions.assertTrue(array.contains(obj2));
    }

    @Test
    void testRetainAllNoElements() throws Exception {
        COSArray array = new COSArray();
        TestCOSBase obj1 = new TestCOSBase("1");
        TestCOSBase obj2 = new TestCOSBase("2");
        array.add(obj1);
        array.add(obj2);

        Collection<COSBase> toRetain = new ArrayList<>();
        toRetain.add(new TestCOSBase("4")); // Different object instances
        toRetain.add(new TestCOSBase("5"));

        array.retainAll(toRetain);

        Assertions.assertTrue(array.isEmpty());
    }

    @Test
    void testRetainAllWithNull() throws Exception {
        COSArray array = new COSArray();
        TestCOSBase obj1 = new TestCOSBase("1");
        array.add(obj1);
        array.add(null); // COSArray can contain nulls

        Collection<COSBase> toRetain = new ArrayList<>();
        toRetain.add(obj1);
        toRetain.add(null);

        array.retainAll(toRetain);

        Assertions.assertEquals(2, array.size());
        Assertions.assertTrue(array.contains(obj1));
        Assertions.assertTrue(array.contains(null));
    }

    @Test
    void testRetainAllOnEmptyArray() throws Exception {
        COSArray array = new COSArray();
        Collection<COSBase> toRetain = new ArrayList<>();
        toRetain.add(new TestCOSBase("1"));

        array.retainAll(toRetain);

        Assertions.assertTrue(array.isEmpty());
    }

    @Test
    void testRetainAllNullCollection() throws Exception {
        COSArray array = new COSArray();
        array.add(new TestCOSBase("1"));

        Assertions.assertThrows(NullPointerException.class, () -> {
            array.retainAll(null);
        });
    }
}