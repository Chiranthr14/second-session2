import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalciTest {
    Calci c = new Calci();

    @Test
    void testAdd() { assertEquals(5, c.add(2, 3)); }

    @Test
    void testSub() { assertEquals(1, c.sub(3, 2)); }

    @Test
    void testMul() { assertEquals(6, c.mul(2, 3)); }

    @Test
    void testDiv() { assertEquals(2, c.div(6, 3)); }

    @Test
    void testDivZero() {
        assertThrows(ArithmeticException.class, () -> c.div(5, 0));
    }
}