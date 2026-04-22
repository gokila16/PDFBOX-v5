package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class COSDocument_getLinearizedDictionary_Test {

    @Test
    public void getLinearizedDictionaryReturnsDictionaryWhenLinearized() throws IOException, URISyntaxException {
        // Setup
        COSObject cosObject = new COSObject(new COSObjectable() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // Mock implementation
            }
        }, new COSObjectKey(1, 0));
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.LINEARIZED, new COSBoolean(true));
        // Mocking the behavior of getObjectFromPool
        Map<COSObjectKey, Long> xrefTable = new HashMap<>();
        xrefTable.put(new COSObjectKey(1, 0), 1L);

        // Method call
        COSDictionary result = getLinearizedDictionary(xrefTable);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSDictionary);
    }

    @Test
    public void getLinearizedDictionaryReturnsNullWhenNotLinearized() throws IOException, URISyntaxException {
        // Setup
        COSObject cosObject = new COSObject(new COSObjectable() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // Mock implementation
            }
        }, new COSObjectKey(1, 0));
        COSDictionary cosDictionary = new COSDictionary();
        // Mocking the behavior of getObjectFromPool
        Map<COSObjectKey, Long> xrefTable = new HashMap<>();
        xrefTable.put(new COSObjectKey(1, 0), 1L);

        // Method call
        COSDictionary result = getLinearizedDictionary(xrefTable);

        // Assertions
        Assertions.assertNull(result);
    }

    @Test
    public void getLinearizedDictionaryHandlesEmptyXrefTable() throws IOException, URISyntaxException {
        // Setup
        Map<COSObjectKey, Long> xrefTable = new HashMap<>();

        // Method call
        COSDictionary result = getLinearizedDictionary(xrefTable);

        // Assertions
        Assertions.assertNull(result);
    }

    private COSDictionary getLinearizedDictionary(Map<COSObjectKey, Long> xrefTable) {
        // get all keys with a positive offset in ascending order, as the linearization dictionary shall be the first
        // within the pdf
        List<COSObjectKey> objectKeys = xrefTable.entrySet().stream() //
                .filter(e -> e.getValue() > 0L) //
                .sorted(Entry.comparingByValue()) //
                .map(Entry::getKey) //
                .collect(Collectors.toList());
        for (COSObjectKey objectKey : objectKeys) {
            COSObject objectFromPool = getObjectFromPool(objectKey);
            COSBase realObject = objectFromPool.getObject();
            if (realObject instanceof COSDictionary) {
                COSDictionary dic = (COSDictionary) realObject;
                if (dic.getCOSObject(COSName.LINEARIZED) != null) {
                    return dic;
                }
            }
        }
        return null;
    }

    private COSObject getObjectFromPool(COSObjectKey objectKey) {
        // Mock implementation for the purpose of this test
        return new COSObject(new COSObjectable() {
            @Override
            public void accept(ICOSVisitor visitor) throws IOException {
                // Mock implementation
            }
        }, objectKey);
    }
}