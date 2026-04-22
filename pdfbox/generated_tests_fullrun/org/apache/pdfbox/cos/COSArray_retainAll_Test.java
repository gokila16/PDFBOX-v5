package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSArray_retainAll_Test
{
    @Test
    public void retainAllModifiesCollection() throws Exception
    {
        // Setup:
        COSBase b1 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSBase b2 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSBase b3 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSArray cosArray = new COSArray();
        cosArray.add(b1);
        cosArray.add(b2);
        cosArray.add(b3);
        List<COSBase> objectsToRetain = new ArrayList<>();
        objectsToRetain.add(b2);

        // Method calls:
        cosArray.retainAll(objectsToRetain);

        // Assertions:
        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertSame(b2, cosArray.get(0));
    }

    @Test
    public void retainAllDoesNotModifyCollection() throws Exception
    {
        // Setup:
        COSBase b1 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSBase b2 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSBase b3 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSArray cosArray = new COSArray();
        cosArray.add(b1);
        cosArray.add(b2);
        cosArray.add(b3);
        List<COSBase> objectsToRetain = new ArrayList<>();
        objectsToRetain.add(b1);
        objectsToRetain.add(b2);
        objectsToRetain.add(b3);

        // Method calls:
        cosArray.retainAll(objectsToRetain);

        // Assertions:
        Assertions.assertEquals(3, cosArray.size());
        Assertions.assertSame(b1, cosArray.get(0));
        Assertions.assertSame(b2, cosArray.get(1));
        Assertions.assertSame(b3, cosArray.get(2));
    }

    @Test
    public void retainAllWithEmptyObjectsListModifiesCollection() throws Exception
    {
        // Setup:
        COSBase b1 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSBase b2 = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        };
        COSArray cosArray = new COSArray();
        cosArray.add(b1);
        cosArray.add(b2);
        List<COSBase> objectsToRetain = new ArrayList<>();

        // Method calls:
        cosArray.retainAll(objectsToRetain);

        // Assertions:
        Assertions.assertEquals(0, cosArray.size());
    }

    @Test
    public void retainAllThrowsNullPointerExceptionWhenObjectsListIsNull() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // No-op for test stub
            }
        });
        Collection<COSBase> objectsToRetain = (Collection<COSBase>) null;

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.retainAll(objectsToRetain));
    }
}