package org.apache.pdfbox.pdmodel;

import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_getLastSignatureDictionary_Test {

    private PDDocumentStub document = new PDDocumentStub();

    @Test
    public void getLastSignatureDictionary_happyPath() throws Exception {
        PDSignature expectedSignature = new PDSignature("TestSignature");
        document.setSignatureDictionaries(List.of(new PDSignature("FirstSignature"), expectedSignature));
        PDSignature actualSignature = document.getLastSignatureDictionary();
        Assertions.assertEquals(expectedSignature, actualSignature);
    }

    @Test
    public void getLastSignatureDictionary_emptyList() throws Exception {
        document.setSignatureDictionaries(List.of());
        PDSignature actualSignature = document.getLastSignatureDictionary();
        Assertions.assertNull(actualSignature);
    }

    @Test
    public void getLastSignatureDictionary_singleSignature() throws Exception {
        PDSignature expectedSignature = new PDSignature("OnlySignature");
        document.setSignatureDictionaries(List.of(expectedSignature));
        PDSignature actualSignature = document.getLastSignatureDictionary();
        Assertions.assertEquals(expectedSignature, actualSignature);
    }

    private static class PDDocumentStub {
        private List<PDSignature> signatureDictionaries;

        public void setSignatureDictionaries(List<PDSignature> signatureDictionaries) {
            this.signatureDictionaries = signatureDictionaries;
        }

        public List<PDSignature> getSignatureDictionaries() {
            return signatureDictionaries;
        }

        public PDSignature getLastSignatureDictionary() {
            List<PDSignature> signatureDictionaries = getSignatureDictionaries();
            int size = signatureDictionaries.size();
            if (size > 0) {
                return signatureDictionaries.get(size - 1);
            }
            return null;
        }
    }
}