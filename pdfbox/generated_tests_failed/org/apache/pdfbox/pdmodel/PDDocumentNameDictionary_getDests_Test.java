package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDDestinationNameTreeNode;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDDocumentNameDictionary_getDests_Test {

    // Custom MockCOSDictionary to control getCOSDictionary(COSName) behavior
    static class MockCOSDictionary extends COSDictionary {
        private COSDictionary destsValue;
        public MockCOSDictionary(COSDictionary destsValue) {
            this.destsValue = destsValue;
        }
        @Override
        public COSDictionary getCOSDictionary(COSName key) {
            if (COSName.DESTS.equals(key)) {
                return destsValue;
            }
            return null;
        }
    }

    // Custom MockPDDocumentCatalog to control getNamesDictionary() and getCOSObject() behavior
    static class MockPDDocumentCatalog extends PDDocumentCatalog {
        private COSDictionary namesDictionary;
        private COSDictionary cosObjectDictionary;

        public MockPDDocumentCatalog(COSDictionary namesDictionary, COSDictionary cosObjectDictionary) {
            // FIX: The NullPointerException occurs because PDDocumentCatalog's constructor
            // attempts to use the PDDocument object passed to it. Passing null causes an NPE.
            // Provide a non-null (even if empty) PDDocument instance.
            super(new PDDocument()); 
            this.namesDictionary = namesDictionary;
            this.cosObjectDictionary = cosObjectDictionary;
        }

        // The original comment "Fix for Error 2: Removed @Override annotation." is kept as-is
        // from the failing test, indicating this method might not be an override in the
        // current environment.
        public COSDictionary getNamesDictionary() {
            return namesDictionary;
        }

        @Override
        public COSDictionary getCOSObject() {
            return cosObjectDictionary;
        }
    }

    @Test
    void getDestsReturnsNodeWhenNameDictionaryHasDests() throws Exception {
        // Setup:
        COSDictionary expectedDestsDict = new COSDictionary();
        MockCOSDictionary namesDictionaryMock = new MockCOSDictionary(expectedDestsDict);
        MockCOSDictionary catalogCosObjectDictMock = new MockCOSDictionary(null); // Catalog's COSObject does not have DESTS
        MockPDDocumentCatalog catalogMock = new MockPDDocumentCatalog(namesDictionaryMock, catalogCosObjectDictMock);
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalogMock);
        
        // Method calls:
        PDDestinationNameTreeNode result = instance.getDests();
        
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDDestinationNameTreeNode.class, result);
        Assertions.assertSame(expectedDestsDict, result.getCOSObject());
    }

    @Test
    void getDestsReturnsNodeWhenCatalogHasDestsAndNameDictionaryDoesNot() throws Exception {
        // Setup:
        COSDictionary expectedDestsDict = new COSDictionary();
        MockCOSDictionary namesDictionaryMock = new MockCOSDictionary(null); // Name dictionary does not have DESTS
        MockCOSDictionary catalogCosObjectDictMock = new MockCOSDictionary(expectedDestsDict); // Catalog's COSObject has DESTS
        MockPDDocumentCatalog catalogMock = new MockPDDocumentCatalog(namesDictionaryMock, catalogCosObjectDictMock);
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalogMock);
        
        // Method calls:
        PDDestinationNameTreeNode result = instance.getDests();
        
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDDestinationNameTreeNode.class, result);
        Assertions.assertSame(expectedDestsDict, result.getCOSObject());
    }

    @Test
    void getDestsReturnsNullWhenNeitherHasDests() throws Exception {
        // Setup:
        MockCOSDictionary namesDictionaryMock = new MockCOSDictionary(null); // Name dictionary does not have DESTS
        MockCOSDictionary catalogCosObjectDictMock = new MockCOSDictionary(null); // Catalog's COSObject does not have DESTS
        MockPDDocumentCatalog catalogMock = new MockPDDocumentCatalog(namesDictionaryMock, catalogCosObjectDictMock);
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalogMock);
        
        // Method calls:
        PDDestinationNameTreeNode result = instance.getDests();
        
        // Assertions:
        Assertions.assertNull(result);
    }
}