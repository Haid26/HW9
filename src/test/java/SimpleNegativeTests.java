import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimpleNegativeTests {
    @Test
    public void sampleTest() {
        assertTrue(false);
    }

    @Test
    public void sampleTest1() {
        assertTrue(1 == 2);
    }

    @Test
    public void sampleTest2() {
        assertFalse(2 == 2);
    }
}
