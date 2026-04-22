import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FontMapperImpl {
    HashMap<String, ArrayList<String>> substitutes = new HashMap<>();

    public void addSubstitute(String match, String replace) {
        String lowerCaseMatch = match.toLowerCase(Locale.ENGLISH);
        substitutes.computeIfAbsent(lowerCaseMatch, key -> new ArrayList<>()).add(replace);
    }
}

public class FontMapperImpl_addSubstitute_Test {

    @Test
    public void addSubstitute_happyPath() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        instance.addSubstitute("test", "test");
        Assertions.assertTrue(instance.substitutes.get("test".toLowerCase(Locale.ENGLISH)).contains("test"));
    }

    @Test
    public void addSubstitute_edgeCase() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        instance.addSubstitute("test", "test1");
        instance.addSubstitute("test", "test2");
        Assertions.assertTrue(instance.substitutes.get("test".toLowerCase(Locale.ENGLISH)).contains("test1"));
        Assertions.assertTrue(instance.substitutes.get("test".toLowerCase(Locale.ENGLISH)).contains("test2"));
    }

    @Test
    public void addSubstitute_nullMatch() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        Assertions.assertThrows(NullPointerException.class, () -> instance.addSubstitute(null, "test"));
    }
}