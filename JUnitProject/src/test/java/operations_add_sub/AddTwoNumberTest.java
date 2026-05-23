package operations_add_sub;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class AddTwoNumberTest {

    @Test
    void testAdd() {

        AddTwoNumber calc = new AddTwoNumber();

        int result = calc.add(2, 3);

        assertEquals(5, result);
    }

    @Test
    void testSubtract() {

        AddTwoNumber calc = new AddTwoNumber();

        int result = calc.subtract(2, 3);

        assertEquals(-1, result);
    }

}
