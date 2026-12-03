import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FixedCostTest {
    @Test
    void create_day32_throws() {
        assertThrows(IllegalArgumentException.class, () -> new FixedCost("スマホ代", 2000, 32));
    }

    @Test
    void create_day31_ok() {
        assertDoesNotThrow(() -> new FixedCost("スマホ代", 2000, 31));
    }
}
