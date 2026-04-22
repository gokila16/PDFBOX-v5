package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class PDComplexFileSpecification_getFilename_Test
{
    @Test
    void getFilenameReturnsUnicodeWhenAvailable() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFileUnicode("unicode.txt");
        String actualFilename = instance.getFilename();
        Assertions.assertEquals("unicode.txt", actualFilename);
    }

    @Test
    void getFilenameReturnsDosWhenUnicodeIsNullAndDosIsAvailable() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFileUnicode(null);
        instance.setFileDos("dos.txt");
        String actualFilename = instance.getFilename();
        Assertions.assertEquals("dos.txt", actualFilename);
    }

    @Test
    void getFilenameReturnsMacWhenUnicodeAndDosAreNullAndMacIsAvailable() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFileUnicode(null);
        instance.setFileDos(null);
        instance.setFileMac("mac.txt");
        String actualFilename = instance.getFilename();
        Assertions.assertEquals("mac.txt", actualFilename);
    }

    @Test
    void getFilenameReturnsUnixWhenUnicodeDosMacAreNullAndUnixIsAvailable() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFileUnicode(null);
        instance.setFileDos(null);
        instance.setFileMac(null);
        instance.setFileUnix("unix.txt");
        String actualFilename = instance.getFilename();
        Assertions.assertEquals("unix.txt", actualFilename);
    }

    @Test
    void getFilenameReturnsFEntryWhenAllOthersAreNullAndFEntryIsAvailable() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFileUnicode(null);
        instance.setFileDos(null);
        instance.setFileMac(null);
        instance.setFileUnix(null);
        instance.setFile("f_entry.txt");
        String actualFilename = instance.getFilename();
        Assertions.assertEquals("f_entry.txt", actualFilename);
    }

    @Test
    void getFilenameReturnsNullWhenAllFilenamesAreNull() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFileUnicode(null);
        instance.setFileDos(null);
        instance.setFileMac(null);
        instance.setFileUnix(null);
        instance.setFile(null);
        String actualFilename = instance.getFilename();
        Assertions.assertEquals(null, actualFilename);
    }
}