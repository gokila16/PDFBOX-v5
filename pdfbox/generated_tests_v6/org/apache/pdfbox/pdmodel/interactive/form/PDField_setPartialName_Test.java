package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDField_setPartialName_Test {

    @Test
    void setPartialName_validName() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        String validName = "ValidName";
        dictionary.setString(COSName.T, validName);
        Assertions.assertEquals(validName, dictionary.getString(COSName.T));
    }

    @Test
    void setPartialName_nameWithPeriod() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        String invalidName = "Invalid.Name";
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            dictionary.setString(COSName.T, invalidName);
        });
    }

    @Test
    void setPartialName_emptyString() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        String emptyName = "";
        dictionary.setString(COSName.T, emptyName);
        Assertions.assertEquals(emptyName, dictionary.getString(COSName.T));
    }
}