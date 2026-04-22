package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

class DefaultResourceCache {
    private final Map<COSObject, SoftReference<PDXObject>> xobjects = new HashMap<>();

    public PDXObject getXObject(COSObject indirect) {
        SoftReference<PDXObject> xobject = xobjects.get(indirect);
        if (xobject != null) {
            return xobject.get();
        }
        return null;
    }

    public void addXObject(COSObject indirect, PDXObject xobject) {
        xobjects.put(indirect, new SoftReference<>(xobject));
    }
}

class COSObject {
    private final int id;

    public COSObject(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof COSObject)) return false;
        COSObject other = (COSObject) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

class PDXObject {
    private final String name;

    public PDXObject(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class DefaultResourceCache_getXObject_Test {

    private DefaultResourceCache resourceCache;
    private COSObject testCOSObject;
    private PDXObject testPDXObject;

    @BeforeEach
    public void setUp() {
        resourceCache = new DefaultResourceCache();
        testCOSObject = new COSObject(1);
        testPDXObject = new PDXObject("TestXObject");
        resourceCache.addXObject(testCOSObject, testPDXObject);
    }

    @Test
    public void testGetXObject_ReturnsCorrectXObject() {
        PDXObject retrievedXObject = resourceCache.getXObject(testCOSObject);
        assertEquals(testPDXObject.getName(), retrievedXObject.getName(), "The retrieved XObject should match the original.");
    }

    @Test
    public void testGetXObject_ReturnsNullForNonExistentXObject() {
        COSObject nonExistentCOSObject = new COSObject(2);
        PDXObject retrievedXObject = resourceCache.getXObject(nonExistentCOSObject);
        assertNull(retrievedXObject, "The retrieved XObject should be null for a non-existent COSObject.");
    }
}