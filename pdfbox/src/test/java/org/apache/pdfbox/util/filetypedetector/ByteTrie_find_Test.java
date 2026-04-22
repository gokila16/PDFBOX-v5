package org.apache.pdfbox.util.filetypedetector;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ByteTrie_find_Test {

    @Test
    public void findEmptyBytesArrayReturnsNullByDefault() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        // Method calls:
        byte[] bytes = new byte[0];
        String result = instance.find(bytes);
        // Assertions:
        assertNull(result);
    }

    @Test
    public void findEmptyBytesArrayReturnsDefaultValue() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("DEFAULT_ROOT_VALUE");
        // Method calls:
        byte[] bytes = new byte[0];
        String result = instance.find(bytes);
        // Assertions:
        assertEquals("DEFAULT_ROOT_VALUE", result);
    }

    @Test
    public void findNonExistentKeyNoPrefixMatchReturnsNull() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.put(new byte[]{1, 2, 3}, "VALUE_ABC");
        // Method calls:
        byte[] bytes = new byte[]{4, 5, 6};
        String result = instance.find(bytes);
        // Assertions:
        assertNull(result);
    }

    @Test
    public void findNonExistentKeyNoPrefixMatchReturnsDefaultValue() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("DEFAULT_ROOT_VALUE");
        instance.put(new byte[]{1, 2, 3}, "VALUE_ABC");
        // Method calls:
        byte[] bytes = new byte[]{4, 5, 6};
        String result = instance.find(bytes);
        // Assertions:
        assertEquals("DEFAULT_ROOT_VALUE", result);
    }

    @Test
    public void findNonExistentKeyPartialPrefixMatchReturnsPrefixValue() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("DEFAULT_ROOT_VALUE");
        instance.put(new byte[]{1, 2}, "VALUE_AB");
        instance.put(new byte[]{1, 2, 3}, "VALUE_ABC");
        // Method calls:
        byte[] bytes = new byte[]{1, 2, 4};
        String result = instance.find(bytes);
        
       // Assertions:
        assertEquals("VALUE_AB", result);
    }

    @Test
    public void findExistingKeyWithValueAtEnd() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("DEFAULT_ROOT_VALUE");
        instance.put(new byte[]{1, 2, 3}, "VALUE_ABC");
        // Method calls:
        byte[] bytes = new byte[]{1, 2, 3};
        String result = instance.find(bytes);
        // Assertions:
        assertEquals("VALUE_ABC", result);
    }

    @Test
    public void findExistingKeyWithValueAtIntermediateNodeNoValueAtEnd() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("DEFAULT_ROOT_VALUE");
        instance.put(new byte[]{1, 2}, "VALUE_AB");
        instance.put(new byte[]{1, 2, 3}, null);
        // Method calls:
        byte[] bytes = new byte[]{1, 2, 3};
        String result = instance.find(bytes);
        // Assertions:
        assertEquals("VALUE_AB", result);
    }

    @Test
    public void findExistingKeyWithValueAtIntermediateAndEndNode() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("DEFAULT_ROOT_VALUE");
        instance.put(new byte[]{1, 2}, "VALUE_AB");
        instance.put(new byte[]{1, 2, 3}, "VALUE_ABC");
        // Method calls:
        byte[] bytes = new byte[]{1, 2, 3};
        String result = instance.find(bytes);
        // Assertions:
        assertEquals("VALUE_ABC", result);
    }

    @Test
    public void findExistingKeyNoValuesSetReturnsNull() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.put(new byte[]{1, 2, 3}, null);
        // Method calls:
        byte[] bytes = new byte[]{1, 2, 3};
        String result = instance.find(bytes);
        // Assertions:
        assertNull(result);
    }

    @Test
    public void findExistingKeyNoValuesSetReturnsDefaultValue() throws Exception {
        // Setup:
        ByteTrie<String> instance = new ByteTrie<>(); // Added diamond operator for type inference
        instance.setDefaultValue("GLOBAL_DEFAULT");
        instance.put(new byte[]{1, 2, 3}, null);
        // Method calls:
        byte[] bytes = new byte[]{1, 2, 3};
        String result = instance.find(bytes);
        // Assertions:
        assertEquals("GLOBAL_DEFAULT", result);
    }
}