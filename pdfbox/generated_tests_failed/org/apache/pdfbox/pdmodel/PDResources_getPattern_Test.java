package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_getPattern_Test
{
    @Test
    public void getPattern_noPatternFound() throws IOException
    {
        // Scenario: No pattern resource exists for the given name, and no cache is active.
        // Covers branches: Branch 1 (false), Branch 3 (false), Branch 4 (false)
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSDictionary patternsDict = new COSDictionary();
        resourcesDict.setItem(COSName.PATTERN, patternsDict);
        PDResources instance = new PDResources(resourcesDict);
        COSName name = new COSName("nonExistentPattern");
        // Method calls:
        PDAbstractPattern result = instance.getPattern(name);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getPattern_patternFoundInCache() throws IOException
    {
        // Scenario: A pattern resource is found in the cache, leading to an early return.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSDictionary patternsDict = new COSDictionary();
        resourcesDict.setItem(COSName.PATTERN, patternsDict);
        ResourceCache mockCache = new ResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("cachedPattern");
        COSObject indirectObject = new COSObject(new COSDictionary());
        patternsDict.setItem(name, indirectObject);
        PDAbstractPattern expectedPattern = PDAbstractPattern.create(new COSDictionary(), null);
        mockCache.put(indirectObject, expectedPattern);
        // Method calls:
        PDAbstractPattern result = instance.getPattern(name);
        // Assertions:
        Assertions.assertSame(expectedPattern, result);
    }

    @Test
    public void getPattern_patternNotInCacheButCreatedFromDictionary() throws IOException
    {
        // Scenario: Pattern not in cache, but its definition is a COSDictionary, so a new pattern is created and then put into the cache.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (true), Branch 4 (true)
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSDictionary patternsDict = new COSDictionary();
        resourcesDict.setItem(COSName.PATTERN, patternsDict);
        ResourceCache mockCache = new ResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("newPattern");
        COSDictionary patternDefinition = new COSDictionary(); // Create the definition first
        COSObject indirectObject = new COSObject(patternDefinition); // Create COSObject with the definition
        patternsDict.setItem(name, indirectObject);
        // mockCache.getPattern(indirectObject) will return null by default
        // Method calls:
        PDAbstractPattern result = instance.getPattern(name);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAbstractPattern.class, result);
        // Cannot assert mockCache.put was called without mocking framework.
    }

    @Test
    public void getPattern_patternNotInCacheAndBaseNotDictionary() throws IOException
    {
        // Scenario: Pattern not in cache, and its definition is not a COSDictionary (e.g., COSName), so no pattern is created.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (false), Branch 4 (true)
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSDictionary patternsDict = new COSDictionary();
        resourcesDict.setItem(COSName.PATTERN, patternsDict);
        ResourceCache mockCache = new ResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("invalidPattern");
        COSName someOtherType = new COSName("someOtherType"); // Create the COSName first
        COSObject indirectObject = new COSObject(someOtherType); // Create COSObject with the COSName
        patternsDict.setItem(name, indirectObject);
        // mockCache.getPattern(indirectObject) will return null by default
        // Method calls:
        PDAbstractPattern result = instance.getPattern(name);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getPattern_ioExceptionDuringPatternCreation() throws Exception
    {
        // Scenario: An IOException occurs when PDAbstractPattern.create is called due to a malformed pattern dictionary.
        // Covers branches: Branch 3 (true)
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSDictionary patternsDict = new COSDictionary();
        resourcesDict.setItem(COSName.PATTERN, patternsDict);
        PDResources instance = new PDResources(resourcesDict); // No cache to simplify
        COSName name = new COSName("malformedPattern");
        COSDictionary malformedPatternDefinition = new COSDictionary();
        // Intentionally omit required entries like /Type or /PatternType to cause IOException in PDAbstractPattern.create
        patternsDict.setItem(name, malformedPatternDefinition);
        // Method calls:
        // The call is wrapped in a lambda for assertThrows
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getPattern(name));
    }

    @Test
    public void getPattern_indirectIsNullButBaseIsDictionary() throws IOException
    {
        // Scenario: `getIndirect` returns null, but `get` returns a COSDictionary, so a new pattern is created without cache interaction.
        // Covers branches: Branch 1 (false), Branch 3 (true), Branch 4 (false)
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSDictionary patternsDict = new COSDictionary();
        resourcesDict.setItem(COSName.PATTERN, patternsDict);
        PDResources instance = new PDResources(resourcesDict); // No cache
        COSName name = new COSName("indirectNullPattern");
        COSDictionary patternDefinition = new COSDictionary();
        // Set item as COSDictionary directly, so getIndirect (looking for COSObject) returns null,
        // but get (looking for COSBase) finds the dictionary.
        patternsDict.setItem(name, patternDefinition);
        // Method calls:
        PDAbstractPattern result = instance.getPattern(name);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAbstractPattern.class, result);
    }
}