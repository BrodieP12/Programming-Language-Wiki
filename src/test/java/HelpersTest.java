import org.example.shared.Helpers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelpersTest {

    @Test
    void round() {
        assertEquals("3.5", Helpers.round(3.54, 1));
        assertEquals("3.6", Helpers.round(3.55, 1));
        assertEquals("3.6", Helpers.round(3.56, 1));
        assertEquals("1.5", Helpers.round(1.54, 1));
        assertEquals("1.6", Helpers.round(1.55, 1));
        assertEquals("1.6", Helpers.round(1.56, 1));
    }
}