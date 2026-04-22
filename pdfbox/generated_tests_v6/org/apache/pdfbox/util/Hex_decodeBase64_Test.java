import java.util.Base64;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

class Hex_decodeBase64_Test {

    @Test
    void decodeBase64_happyPath() throws Exception {
        String base64Value = "SGVsbG8gV29ybGQ="; // "Hello World" in base64
        byte[] decodedBytes = Base64.getDecoder().decode(base64Value);
        Assertions.assertArrayEquals(new byte[]{72, 101, 108, 108, 111, 32, 87, 111, 114, 108, 100}, decodedBytes);
    }

    @Test
    void decodeBase64_edgeCase_emptyString() throws Exception {
        String base64Value = ""; 
        byte[] decodedBytes = Base64.getDecoder().decode(base64Value);
        Assertions.assertArrayEquals(new byte[]{}, decodedBytes);
    }

    @Test
    void decodeBase64_invalidBase64() throws Exception {
        String base64Value = "InvalidBase64@String"; 
        Assertions.assertThrows(IllegalArgumentException.class, () -> Base64.getDecoder().decode(base64Value));
    }
}