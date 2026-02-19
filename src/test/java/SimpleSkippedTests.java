import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Disabled
public class SimpleSkippedTests {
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
