import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

// Dummy COSName and COSArray classes to make the test compilable.
// In a real project, these would be provided by the application's source code.
// Making them public to resolve potential access issues when compiling within the project context.
public class COSName {
    private final String name;

    public COSName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class COSArray {
    private final List<Object> objects;

    public COSArray() {
        this.objects = new ArrayList<>();
    }

    public void add(Object obj) {
        this.objects.add(obj);
    }

    public int size() {
        return this.objects.size();
    }

    // The method under test, copied verbatim from the plan.
    public String getName(int index, String defaultValue) {
        String retval = defaultValue;
        if (index < size()) {
            Object obj = objects.get(index);
            if (obj instanceof COSName) {
                retval = ((COSName) obj).getName();
            }
        }
        return retval;