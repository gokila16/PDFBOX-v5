package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
// The original import for PDDestinationNameTreeNode caused a "cannot find symbol" error.
// This class is not listed in the allowed SOURCE FILE IMPORTS and is likely an internal or unavailable class.
// Therefore, it must be removed.

import java.lang.reflect.Constructor; // Added for reflection to instantiate PDNameTreeNode

public class PDNameTreeNode_getUpperLimit_Test
{
    @Test
    public void getUpperLimitReturnsCorrectStringWhenLimitsArrayHasStringAtIndexOne() throws Exception
    {
        // Setup:
        COSDictionary nodeDict = new COSDictionary();
        COSArray limitsArray = new COSArray();
        COSString dummyString = new COSString("dummy");
        limitsArray.add(dummyString);
        COSString expectedString = new COSString("UpperLimitValue");
        limitsArray.add(expectedString);
        nodeDict.setItem(COSName.LIMITS, limitsArray);
        
        // PDNameTreeNode is an abstract class with a protected constructor.
        // To test its public method getUpperLimit(), we must instantiate it.
        // Since PDDestinationNameTreeNode is unavailable/disallowed, we use reflection
        // to bypass the protected constructor and create an instance of PDNameTreeNode.
        // We use COSString.class as the generic type argument because COSString implements COSObjectable.
        Constructor<PDNameTreeNode> constructor = PDNameTreeNode.class.getDeclaredConstructor(COSDictionary.class, Class.class);
        constructor.setAccessible(true); // Allow access to the protected constructor
        PDNameTreeNode<COSString> treeNode = (PDNameTreeNode<COSString>) constructor.newInstance(nodeDict, COSString.class);
        
        // Method calls:
        String result = treeNode.getUpperLimit();
        // Assertions:
        Assertions.assertEquals("UpperLimitValue", result);
    }

    @Test
    public void getUpperLimitReturnsNullWhenLimitsEntryIsMissing() throws Exception
    {
        // Setup:
        COSDictionary nodeDict = new COSDictionary();
        
        // Instantiate PDNameTreeNode using reflection
        Constructor<PDNameTreeNode> constructor = PDNameTreeNode.class.getDeclaredConstructor(COSDictionary.class, Class.class);
        constructor.setAccessible(true); // Allow access to the protected constructor
        PDNameTreeNode<COSString> treeNode = (PDNameTreeNode<COSString>) constructor.newInstance(nodeDict, COSString.class);
        
        // Method calls:
        String result = treeNode.getUpperLimit();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getUpperLimitReturnsNullWhenLimitsEntryIsNotAnArray() throws Exception
    {
        // Setup:
        COSDictionary nodeDict = new COSDictionary();
        COSString nonArrayValue = new COSString("NotAnArray");
        nodeDict.setItem(COSName.LIMITS, nonArrayValue);
        
        // Instantiate PDNameTreeNode using reflection
        Constructor<PDNameTreeNode> constructor = PDNameTreeNode.class.getDeclaredConstructor(COSDictionary.class, Class.class);
        constructor.setAccessible(true); // Allow access to the protected constructor
        PDNameTreeNode<COSString> treeNode = (PDNameTreeNode<COSString>) constructor.newInstance(nodeDict, COSString.class);
        
        // Method calls:
        String result = treeNode.getUpperLimit();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getUpperLimitReturnsNullWhenLimitsArrayIsEmpty() throws Exception
    {
        // Setup:
        COSDictionary nodeDict = new COSDictionary();
        COSArray limitsArray = new COSArray();
        nodeDict.setItem(COSName.LIMITS, limitsArray);
        
        // Instantiate PDNameTreeNode using reflection
        Constructor<PDNameTreeNode> constructor = PDNameTreeNode.class.getDeclaredConstructor(COSDictionary.class, Class.class);
        constructor.setAccessible(true); // Allow access to the protected constructor
        PDNameTreeNode<COSString> treeNode = (PDNameTreeNode<COSString>) constructor.newInstance(nodeDict, COSString.class);
        
        // Method calls:
        String result = treeNode.getUpperLimit();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getUpperLimitReturnsNullWhenLimitsArrayHasNonStringAtIndexOne() throws Exception
    {
        // Setup:
        COSDictionary nodeDict = new COSDictionary();
        COSArray limitsArray = new COSArray();
        COSString dummyString = new COSString("dummy");
        limitsArray.add(dummyString);
        COSBase nonStringValue = new COSDictionary(); // COSDictionary is COSBase, not COSString
        limitsArray.add(nonStringValue);
        nodeDict.setItem(COSName.LIMITS, limitsArray);
        
        // Instantiate PDNameTreeNode using reflection
        Constructor<PDNameTreeNode> constructor = PDNameTreeNode.class.getDeclaredConstructor(COSDictionary.class, Class.class);
        constructor.setAccessible(true); // Allow access to the protected constructor
        PDNameTreeNode<COSString> treeNode = (PDNameTreeNode<COSString>) constructor.newInstance(nodeDict, COSString.class);
        
        // Method calls:
        String result = treeNode.getUpperLimit();
        // Assertions:
        Assertions.assertNull(result);
    }
}