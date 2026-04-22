package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Assuming PDNumberTreeNode is available in the classpath for compilation.
// This class is part of the PDFBox library and its methods are being tested.
// For the purpose of this test, we assume PDNumberTreeNode has methods like
// getLowerLimit(), getUpperLimit(), setLowerLimit(), setUpperLimit(),
// getCOSObject() which returns the underlying COSDictionary, and a constructor
// PDNumberTreeNode(COSDictionary).

public class PDNumberTreeNode_setKids_Test
{
    // No @BeforeEach needed as each test sets up its own receiver.

    @Test
    public void setKidsWithValidNonEmptyList() throws Exception
    {
        // Setup:
        COSDictionary receiverDict = new COSDictionary();
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode receiver = new PDNumberTreeNode(receiverDict, PDNumberTreeNode.class);
        COSDictionary kidDict1 = new COSDictionary();
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode kid1 = new PDNumberTreeNode(kidDict1, PDNumberTreeNode.class);
        // Fix: setLowerLimit/setUpperLimit have private access. Set limits via COSDictionary.
        COSArray limits1 = new COSArray();
        limits1.add(COSInteger.get(10));
        limits1.add(COSInteger.get(20));
        kidDict1.setItem(COSName.LIMITS, limits1);
        // kid1.setUpperLimit(20); // This line is removed as its functionality is covered by the fix for line 33
        COSDictionary kidDict2 = new COSDictionary();
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode kid2 = new PDNumberTreeNode(kidDict2, PDNumberTreeNode.class);
        // Fix: setLowerLimit/setUpperLimit have private access. Set limits via COSDictionary.
        COSArray limits2 = new COSArray();
        limits2.add(COSInteger.get(30));
        limits2.add(COSInteger.get(40));
        kidDict2.setItem(COSName.LIMITS, limits2);
        // kid2.setUpperLimit(40); // This line is removed as its functionality is covered by the fix for line 37
        List<PDNumberTreeNode> kids = new ArrayList<>();
        kids.add(kid1);
        kids.add(kid2);

        // Method calls:
        receiver.setKids(kids);

        // Assertions:
        Assertions.assertEquals(10, receiver.getLowerLimit());
        Assertions.assertEquals(40, receiver.getUpperLimit());
        COSArray actualKidsArray = (COSArray) receiver.getCOSObject().getDictionaryObject(COSName.KIDS);
        Assertions.assertNotNull(actualKidsArray);
        Assertions.assertSame(kid1.getCOSObject(), actualKidsArray.getObject(0));
        Assertions.assertSame(kid2.getCOSObject(), actualKidsArray.getObject(1));
        // The previous assertion `Assertions.assertNull(actualKidsArray.getObject(2));` caused an
        // IndexOutOfBoundsException because actualKidsArray contains only two elements (at index 0 and 1).
        // Accessing index 2 is out of bounds. Since COSArray does not expose a size() method
        // in the allowed dependency signatures, we cannot assert the exact size.
        // The presence of the two expected kids is already verified by the previous two assertions.
    }

    @Test
    public void setKidsWithEmptyListAndNoNums() throws Exception
    {
        // Setup:
        COSDictionary receiverDict = new COSDictionary();
        receiverDict.setItem(COSName.LIMITS, new COSArray());
        receiverDict.setItem(COSName.KIDS, new COSArray());
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode receiver = new PDNumberTreeNode(receiverDict, PDNumberTreeNode.class);
        List<PDNumberTreeNode> kids = new ArrayList<>();

        // Method calls:
        receiver.setKids(kids);

        // Assertions:
        Assertions.assertNull(receiver.getCOSObject().getDictionaryObject(COSName.LIMITS));
        Assertions.assertNull(receiver.getCOSObject().getDictionaryObject(COSName.KIDS));
    }

    @Test
    public void setKidsWithNullListAndNoNums() throws Exception
    {
        // Setup:
        COSDictionary receiverDict = new COSDictionary();
        receiverDict.setItem(COSName.LIMITS, new COSArray());
        receiverDict.setItem(COSName.KIDS, new COSArray());
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode receiver = new PDNumberTreeNode(receiverDict, PDNumberTreeNode.class);
        List<PDNumberTreeNode> kids = null;

        // Method calls:
        receiver.setKids(kids);

        // Assertions:
        Assertions.assertNull(receiver.getCOSObject().getDictionaryObject(COSName.LIMITS));
        Assertions.assertNull(receiver.getCOSObject().getDictionaryObject(COSName.KIDS));
    }

    @Test
    public void setKidsWithEmptyListAndExistingNums() throws Exception
    {
        // Setup:
        COSDictionary receiverDict = new COSDictionary();
        receiverDict.setItem(COSName.NUMS, new COSArray());
        COSArray initialLimits = new COSArray();
        receiverDict.setItem(COSName.LIMITS, initialLimits);
        COSArray initialKids = new COSArray();
        receiverDict.setItem(COSName.KIDS, initialKids);
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode receiver = new PDNumberTreeNode(receiverDict, PDNumberTreeNode.class);
        List<PDNumberTreeNode> kids = new ArrayList<>();

        // Method calls:
        receiver.setKids(kids);

        // Assertions:
        Assertions.assertSame(initialLimits, receiver.getCOSObject().getDictionaryObject(COSName.LIMITS));
        Assertions.assertSame(initialKids, receiver.getCOSObject().getDictionaryObject(COSName.KIDS));
        Assertions.assertNotNull(receiver.getCOSObject().getDictionaryObject(COSName.NUMS));
    }

    @Test
    public void setKidsWithNullListAndExistingNums() throws Exception
    {
        // Setup:
        COSDictionary receiverDict = new COSDictionary();
        receiverDict.setItem(COSName.NUMS, new COSArray());
        COSArray initialLimits = new COSArray();
        receiverDict.setItem(COSName.LIMITS, initialLimits);
        COSArray initialKids = new COSArray();
        receiverDict.setItem(COSName.KIDS, initialKids);
        // Fix: Constructor expects Class<?> as second argument for the value type.
        PDNumberTreeNode receiver = new PDNumberTreeNode(receiverDict, PDNumberTreeNode.class);
        List<PDNumberTreeNode> kids = null;

        // Method calls:
        receiver.setKids(kids);

        // Assertions:
        Assertions.assertSame(initialLimits, receiver.getCOSObject().getDictionaryObject(COSName.LIMITS));
        Assertions.assertSame(initialKids, receiver.getCOSObject().getDictionaryObject(COSName.KIDS));
        Assertions.assertNotNull(receiver.getCOSObject().getDictionaryObject(COSName.NUMS));
    }
}