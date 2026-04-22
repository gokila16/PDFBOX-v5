package org.apache.pdfbox.pdmodel.common.function;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;

public class PDFunction_getNumberOfInputParameters_Test
{
    @Test
    void initialCallWithEvenSizedDomainArray() throws Exception
    {
        COSDictionary functionDictionary = new COSDictionary();
        COSArray domainArray = new COSArray();
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        PDFunction pdfFunction = new PDFunctionType0(functionDictionary) {
            // The @Override annotation is removed because getDomainValues() is not an overridable method
            // in PDFunctionType0 or PDFunction, causing a compilation error.
            public COSArray getDomainValues() {
                return domainArray;
            }
        };
        int result = pdfFunction.getNumberOfInputParameters();
        Assertions.assertEquals(2, result);
    }

    @Test
    void initialCallWithOddSizedDomainArray() throws Exception
    {
        COSDictionary functionDictionary = new COSDictionary();
        COSArray domainArray = new COSArray();
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        PDFunction pdfFunction = new PDFunctionType0(functionDictionary) {
            // The @Override annotation is removed because getDomainValues() is not an overridable method
            // in PDFunctionType0 or PDFunction, causing a compilation error.
            public COSArray getDomainValues() {
                return domainArray;
            }
        };
        int result = pdfFunction.getNumberOfInputParameters();
        Assertions.assertEquals(1, result);
    }

    @Test
    void initialCallWithEmptyDomainArray() throws Exception
    {
        COSDictionary functionDictionary = new COSDictionary();
        COSArray domainArray = new COSArray();
        PDFunction pdfFunction = new PDFunctionType0(functionDictionary) {
            // The @Override annotation is removed because getDomainValues() is not an overridable method
            // in PDFunctionType0 or PDFunction, causing a compilation error.
            public COSArray getDomainValues() {
                return domainArray;
            }
        };
        int result = pdfFunction.getNumberOfInputParameters();
        Assertions.assertEquals(0, result);
    }

    @Test
    void subsequentCallReturnsCachedValue() throws Exception
    {
        COSDictionary functionDictionary = new COSDictionary();
        COSArray domainArray = new COSArray();
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        domainArray.add( (COSBase) null );
        class TestPDFunctionType0 extends PDFunctionType0 {
            int getDomainValuesCallCount = 0;
            COSArray arrayToReturn;
            public TestPDFunctionType0(COSDictionary dict, COSArray array) {
                super(dict);
                this.arrayToReturn = array;
            }
            // The @Override annotation is removed because getDomainValues() is not an overridable method
            // in PDFunctionType0 or PDFunction, causing a compilation error.
            public COSArray getDomainValues() {
                getDomainValuesCallCount++;
                return arrayToReturn;
            }
        }
        TestPDFunctionType0 pdfFunction = new TestPDFunctionType0(functionDictionary, domainArray);
        int firstResult = pdfFunction.getNumberOfInputParameters();
        int secondResult = pdfFunction.getNumberOfInputParameters();
        Assertions.assertEquals(2, firstResult);
        Assertions.assertEquals(2, secondResult);
        Assertions.assertEquals(1, pdfFunction.getDomainValuesCallCount);
    }
}