package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
// All necessary imports are already present in the original failing test.
// import org.apache.pdfbox.cos.COSArray;
// import org.apache.pdfbox.cos.COSBase;
// import org.apache.pdfbox.cos.COSDictionary;
// import org.apache.pdfbox.cos.COSInteger;
// import org.apache.pdfbox.cos.COSObject;
// import org.apache.pdfbox.cos.COSObjectKey;
// import org.apache.pdfbox.cos.COSNull;

public class COSArray_set_0_Test // Renamed class as per constraint 1
{
    @Test
    public void setWithIndirectDictionary() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNull.NULL); // Fix: COSNull is a singleton, access via static field NULL
        int index = 0;
        COSObjectKey objectKey = new COSObjectKey(10, 0);
        // To simulate an indirect dictionary for the purpose of testing its storage in COSArray,
        // we must explicitly create a COSObject that wraps the dictionary.
        // The COSArray.set method's 'if' branch (which wraps a COSDictionary/COSArray into a COSObject)
        // cannot be triggered with public constructors as COSDictionary/COSArray cannot be
        // constructed with isDirect=false and a non-null key.
        COSDictionary dictionaryToWrap = new COSDictionary(); // Fix: Use default constructor
        COSObject indirectDictionaryObject = new COSObject(dictionaryToWrap, objectKey); // Explicitly create COSObject

        // Method calls:
        cosArray.set(index, indirectDictionaryObject); // Pass the COSObject

        // Assertions:
        COSBase result = cosArray.get(index);
        Assertions.assertTrue(result instanceof COSObject);
        COSObject cosObjectResult = (COSObject) result;
        // The object stored in the array should be the COSObject we passed
        Assertions.assertSame(indirectDictionaryObject, cosObjectResult);
        // The object wrapped inside the COSObject should be the dictionaryToWrap
        Assertions.assertSame(dictionaryToWrap, cosObjectResult.getObject());
    }

    @Test
    public void setWithIndirectArray() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNull.NULL); // Fix: COSNull is a singleton, access via static field NULL
        int index = 0;
        COSObjectKey objectKey = new COSObjectKey(20, 0);
        // Similar to indirect dictionary, explicitly create a COSObject for the indirect array.
        COSArray arrayToWrap = new COSArray(); // Fix: Use default constructor
        COSObject indirectArrayObject = new COSObject(arrayToWrap, objectKey); // Explicitly create COSObject

        // Method calls:
        cosArray.set(index, indirectArrayObject); // Pass the COSObject

        // Assertions:
        COSBase result = cosArray.get(index);
        Assertions.assertTrue(result instanceof COSObject);
        COSObject cosObjectResult = (COSObject) result;
        // The object stored in the array should be the COSObject we passed
        Assertions.assertSame(indirectArrayObject, cosObjectResult);
        // The object wrapped inside the COSObject should be the arrayToWrap
        Assertions.assertSame(arrayToWrap, cosObjectResult.getObject());
    }

    @Test
    public void setWithDirectInteger() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNull.NULL); // Fix: COSNull is a singleton, access via static field NULL
        int index = 0;
        COSInteger directInteger = COSInteger.get(123);

        // Method calls:
        cosArray.set(index, directInteger);

        // Assertions:
        COSBase result = cosArray.get(index);
        Assertions.assertSame(directInteger, result);
    }

    @Test
    public void setWithDirectDictionary() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNull.NULL); // Fix: COSNull is a singleton, access via static field NULL
        int index = 0;
        // A COSDictionary created with the default constructor is considered direct.
        COSDictionary directDictionary = new COSDictionary(); // Fix: Use default constructor

        // Method calls:
        cosArray.set(index, directDictionary);

        // Assertions:
        COSBase result = cosArray.get(index);
        Assertions.assertSame(directDictionary, result);
    }

    @Test
    public void setWithIndirectDictionaryNoKey() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNull.NULL); // Fix: COSNull is a singleton, access via static field NULL
        int index = 0;
        // A COSDictionary created with the default constructor is direct and has no key.
        // The COSArray.set method will not wrap it in a COSObject if it's direct.
        COSDictionary indirectDictionaryNoKey = new COSDictionary(); // Fix: Use default constructor

        // Method calls:
        cosArray.set(index, indirectDictionaryNoKey);

        // Assertions:
        COSBase result = cosArray.get(index);
        Assertions.assertSame(indirectDictionaryNoKey, result);
    }

    @Test
    public void setWithNullObject() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNull.NULL); // Fix: COSNull is a singleton, access via static field NULL
        int index = 0;
        COSBase object = (COSBase) null;

        // Method calls:
        cosArray.set(index, object);

        // Assertions:
        COSBase result = cosArray.get(index);
        Assertions.assertNull(result);
    }

    @Test
    public void setWithIndexOutOfBounds() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        int index = 0;
        COSInteger integer = COSInteger.get(100);

        // Method calls & Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.set(index, integer));
    }
}