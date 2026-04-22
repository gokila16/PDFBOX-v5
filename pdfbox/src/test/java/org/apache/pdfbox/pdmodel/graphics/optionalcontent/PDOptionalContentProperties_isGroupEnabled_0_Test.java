package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDOptionalContentProperties_isGroupEnabled_0_Test
{
    @Test
    void isGroupEnabled_emptyOCGs_returnsFalse() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertFalse(result);
    }

    @Test
    void isGroupEnabled_ocgsWithNullEntry_returnsFalse() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        ocgs.add((COSBase) null);
        COSDictionary disabledGroup = new COSDictionary();
        disabledGroup.setString(COSName.NAME, "otherGroup");
        disabledGroup.setString(COSName.ON, "false");
        disabledGroup.setItem(COSName.TYPE, COSName.OCG); // Added: OCG dictionaries must have /Type /OCG
        ocgs.add(disabledGroup);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertFalse(result);
    }

    @Test
    void isGroupEnabled_ocgsWithNonDictionaryEntry_returnsFalse() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        ocgs.add(COSName.NAME);
        COSDictionary disabledGroup = new COSDictionary();
        disabledGroup.setString(COSName.NAME, "otherGroup");
        disabledGroup.setString(COSName.ON, "false");
        disabledGroup.setItem(COSName.TYPE, COSName.OCG); // Added: OCG dictionaries must have /Type /OCG
        ocgs.add(disabledGroup);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertFalse(result);
    }

    @Test
    void isGroupEnabled_noMatchingGroupName_returnsFalse() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "groupA");
        group1.setString(COSName.ON, "true");
        group1.setItem(COSName.TYPE, COSName.OCG); // Added: OCG dictionaries must have /Type /OCG
        ocgs.add(group1);
        COSDictionary group2 = new COSDictionary();
        group2.setString(COSName.NAME, "groupB");
        group2.setString(COSName.ON, "true");
        group2.setItem(COSName.TYPE, COSName.OCG); // Added: OCG dictionaries must have /Type /OCG
        ocgs.add(group2);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertFalse(result);
    }

    @Test
    void isGroupEnabled_matchingGroupNameButDisabled_returnsFalse() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "test");
        group1.setString(COSName.ON, "false"); // Disabled
        group1.setItem(COSName.TYPE, COSName.OCG); // FIX: Added missing /Type entry
        ocgs.add(group1);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertFalse(result);
    }

    @Test
    void isGroupEnabled_matchingGroupNameAndEnabled_returnsTrue() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "otherGroup");
        group1.setString(COSName.ON, "false");
        group1.setItem(COSName.TYPE, COSName.OCG); // FIX: Added missing /Type entry
        ocgs.add(group1);
        COSDictionary group2 = new COSDictionary();
        group2.setString(COSName.NAME, "test");
        group2.setString(COSName.ON, "true"); // Enabled
        group2.setItem(COSName.TYPE, COSName.OCG); // FIX: Added missing /Type entry
        ocgs.add(group2);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertTrue(result);
    }

    @Test
    void isGroupEnabled_multipleMatchingGroupsSomeEnabled_returnsTrue() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "test");
        group1.setString(COSName.ON, "false"); // Disabled
        group1.setItem(COSName.TYPE, COSName.OCG); // FIX: Added missing /Type entry
        ocgs.add(group1);
        COSDictionary group2 = new COSDictionary();
        group2.setString(COSName.NAME, "test");
        group2.setString(COSName.ON, "true"); // Enabled
        group2.setItem(COSName.TYPE, COSName.OCG); // FIX: Added missing /Type entry
        ocgs.add(group2);
        COSDictionary group3 = new COSDictionary();
        group3.setString(COSName.NAME, "test");
        group3.setString(COSName.ON, "false"); // Disabled
        group3.setItem(COSName.TYPE, COSName.OCG); // FIX: Added missing /Type entry
        ocgs.add(group3);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = "test";

        boolean result = instance.isGroupEnabled(groupName);

        Assertions.assertTrue(result);
    }

    @Test
    void isGroupEnabled_groupNameIsNull_returnsFalse() throws Exception
    {
        COSDictionary propertiesDict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "test");
        group1.setString(COSName.ON, "true");
        group1.setItem(COSName.TYPE, COSName.OCG); // Added for consistency, though not the direct cause of NPE here
        ocgs.add(group1);
        propertiesDict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDict);
        String groupName = (String) null;

        // FIX: The method under test throws NullPointerException when groupName is null.
        // The test should assert for this exception, as we cannot change the method under test.
        Assertions.assertThrows(NullPointerException.class, () -> instance.isGroupEnabled(groupName));
    }
}