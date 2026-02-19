import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimplePositiveTests {
    @Test
    public void sampleTest() {
        assertTrue(true);
    }

    @Test
    public void sampleTest1() {
        assertTrue(1 == 1);
    }

    @Test
    public void sampleTest2() {
        assertFalse(1 == 2);
    }
}
