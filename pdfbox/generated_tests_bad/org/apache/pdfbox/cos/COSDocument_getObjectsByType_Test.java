import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Minimal stub for COSName
// Made public for test class access
public class COSName {
    private final String name;

    private COSName(String name) {
        this.name = name;
    }

    public static COSName get(String name) {
        return new COSName(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        COSName cosName = (COSName) o;
        return Objects.equals(name, cosName.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "/" + name;
    }
}

// Minimal stub for COSObjectKey
// Made public for test class access
public class COSObjectKey {
    private final long objNum;
    private final long genNum;

    public COSObjectKey(long objNum, long genNum) { // Fix: Added